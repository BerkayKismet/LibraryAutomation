package com.library.bookservice.util;

import com.library.bookservice.dto.BookDTO;
import com.library.bookservice.entity.Book;
import com.library.bookservice.entity.BookStatus;
import com.library.bookservice.entity.ReservationStatus;
import com.library.bookservice.repository.ReservationRepository;

public final class BookConverter {
    
    private BookConverter() {
        // Utility class - prevent instantiation
    }
    
    public static Book convertToEntity(BookDTO bookDTO) {
        return Book.builder()
                .title(bookDTO.getTitle())
                .author(bookDTO.getAuthor())
                .isbn(bookDTO.getIsbn())
                .publisher(bookDTO.getPublisher())
                .publicationYear(bookDTO.getPublicationYear())
                .category(bookDTO.getCategory())
                .description(bookDTO.getDescription())
                .totalCopies(bookDTO.getTotalCopies() != null ? bookDTO.getTotalCopies() : 1)
                .availableCopies(bookDTO.getAvailableCopies() != null ? bookDTO.getAvailableCopies() : 1)
                .build();
    }
    
    public static BookDTO convertToDTO(Book book, ReservationRepository reservationRepository) {
        int activeReservations = reservationRepository.countActiveReservationsByBookId(book.getId(), ReservationStatus.ACTIVE);
        boolean canReserve = book.getAvailableCopies() == 0 && activeReservations < 10; // Maksimum 10 rezervasyon
        
        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .publisher(book.getPublisher())
                .publicationYear(book.getPublicationYear())
                .category(book.getCategory())
                .description(book.getDescription())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .status(book.getStatus() != null ? book.getStatus().toString() : BookStatus.AVAILABLE.toString())
                .rating(book.getRating())
                .ratingCount(book.getRatingCount())
                .canReserve(canReserve)
                .activeReservations(activeReservations)
                .build();
    }
}
