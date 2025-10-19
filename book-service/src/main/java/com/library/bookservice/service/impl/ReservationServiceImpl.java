package com.library.bookservice.service.impl;

import com.library.bookservice.dto.ReservationDTO;
import com.library.bookservice.entity.Book;
import com.library.bookservice.entity.Reservation;
import com.library.bookservice.entity.ReservationStatus;
import com.library.bookservice.repository.BookRepository;
import com.library.bookservice.repository.ReservationRepository;
import com.library.bookservice.service.ReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;

    @Override
    public ReservationDTO createReservation(Long userId, Long bookId) {
        // Kitabın var olup olmadığını kontrol et
        if (!bookRepository.existsById(bookId)) {
            throw new RuntimeException("Kitap bulunamadı");
        }

        // Kullanıcının daha önce bu kitabı rezerve edip etmediğini kontrol et
        if (reservationRepository.existsByUserIdAndBookIdAndStatus(userId, bookId, ReservationStatus.ACTIVE)) {
            throw new RuntimeException("Bu kitabı zaten rezerve etmişsiniz");
        }

        // Rezervasyon oluştur
        Reservation reservation = Reservation.builder()
                .userId(userId)
                .bookId(bookId)
                .reservationDate(LocalDateTime.now())
                .expiryDate(LocalDateTime.now().plusDays(3)) // 3 gün süre
                .status(ReservationStatus.ACTIVE)
                .build();

        reservation = reservationRepository.save(reservation);
        
        // Sıra pozisyonunu güncelle
        updateQueuePositions(bookId);
        
        log.info("Rezervasyon oluşturuldu: UserId={}, BookId={}", userId, bookId);
        return convertToDTO(reservation);
    }

    @Override
    public void cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Rezervasyon bulunamadı"));

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
        
        // Sıra pozisyonlarını güncelle
        updateQueuePositions(reservation.getBookId());
        
        log.info("Rezervasyon iptal edildi: ReservationId={}", reservationId);
    }

    @Override
    public ReservationDTO fulfillReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Rezervasyon bulunamadı"));

        reservation.setStatus(ReservationStatus.FULFILLED);
        reservation = reservationRepository.save(reservation);
        
        // Sıra pozisyonlarını güncelle
        updateQueuePositions(reservation.getBookId());
        
        log.info("Rezervasyon yerine getirildi: ReservationId={}", reservationId);
        return convertToDTO(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> getUserReservations(Long userId) {
        return reservationRepository.findByUserIdAndStatus(userId, ReservationStatus.ACTIVE)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> getBookReservations(Long bookId) {
        return reservationRepository.findByBookIdAndStatusOrderByReservationDateAsc(bookId, ReservationStatus.ACTIVE)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void processExpiredReservations() {
        List<Reservation> expiredReservations = reservationRepository
                .findExpiredReservations(ReservationStatus.ACTIVE, LocalDateTime.now());
        
        for (Reservation reservation : expiredReservations) {
            reservation.setStatus(ReservationStatus.EXPIRED);
            reservationRepository.save(reservation);
            log.info("Süresi dolan rezervasyon iptal edildi: ReservationId={}", reservation.getId());
        }
        
        // Sıra pozisyonlarını güncelle
        expiredReservations.stream()
                .map(Reservation::getBookId)
                .distinct()
                .forEach(this::updateQueuePositions);
    }

    @Override
    public void updateQueuePositions(Long bookId) {
        List<Reservation> activeReservations = reservationRepository
                .findActiveReservationsByBookIdOrderByDate(bookId, ReservationStatus.ACTIVE);
        
        for (int i = 0; i < activeReservations.size(); i++) {
            Reservation reservation = activeReservations.get(i);
            reservation.setQueuePosition(i + 1);
            reservationRepository.save(reservation);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean canUserReserve(Long userId, Long bookId) {
        // Kitabın müsait olup olmadığını kontrol et
        Book book = bookRepository.findById(bookId).orElse(null);
        if (book == null || book.getAvailableCopies() > 0) {
            return false; // Kitap müsait ise rezervasyon gerekmez
        }
        
        // Kullanıcının daha önce rezerve edip etmediğini kontrol et
        return !reservationRepository.existsByUserIdAndBookIdAndStatus(userId, bookId, ReservationStatus.ACTIVE);
    }

    private ReservationDTO convertToDTO(Reservation reservation) {
        Book book = bookRepository.findById(reservation.getBookId()).orElse(null);
        
        return ReservationDTO.builder()
                .id(reservation.getId())
                .userId(reservation.getUserId())
                .bookId(reservation.getBookId())
                .bookTitle(book != null ? book.getTitle() : "Bilinmeyen Kitap")
                .bookAuthor(book != null ? book.getAuthor() : "Bilinmeyen Yazar")
                .reservationDate(reservation.getReservationDate())
                .expiryDate(reservation.getExpiryDate())
                .status(reservation.getStatus().toString())
                .queuePosition(reservation.getQueuePosition())
                .notificationSentDate(reservation.getNotificationSentDate())
                .build();
    }
}
