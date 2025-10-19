package com.library.bookservice.repository;

import com.library.bookservice.entity.Reservation;
import com.library.bookservice.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
    List<Reservation> findByUserIdAndStatus(Long userId, ReservationStatus status);
    
    List<Reservation> findByBookIdAndStatusOrderByReservationDateAsc(Long bookId, ReservationStatus status);
    
    Optional<Reservation> findByUserIdAndBookIdAndStatus(Long userId, Long bookId, ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.status = :status AND r.expiryDate < :currentTime")
    List<Reservation> findExpiredReservations(@Param("status") ReservationStatus status, @Param("currentTime") LocalDateTime currentTime);
    
    @Query("SELECT COUNT(r) FROM Reservation r WHERE r.bookId = :bookId AND r.status = :status")
    int countActiveReservationsByBookId(@Param("bookId") Long bookId, @Param("status") ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.bookId = :bookId AND r.status = :status ORDER BY r.reservationDate ASC")
    List<Reservation> findActiveReservationsByBookIdOrderByDate(@Param("bookId") Long bookId, @Param("status") ReservationStatus status);
    
    boolean existsByUserIdAndBookIdAndStatus(Long userId, Long bookId, ReservationStatus status);
}
