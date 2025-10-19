package com.library.bookservice.constants;

public final class BookConstants {
    
    private BookConstants() {
        // Utility class - prevent instantiation
    }
    
    // Reservation limits
    public static final int MAX_RESERVATIONS_PER_BOOK = 10;
    
    // Default values
    public static final int DEFAULT_TOTAL_COPIES = 1;
    public static final int DEFAULT_AVAILABLE_COPIES = 1;
    
    // Error messages
    public static final String BOOK_NOT_FOUND = "Kitap bulunamadı";
    public static final String BOOK_NOT_AVAILABLE = "Kitap şu anda müsait değil";
    public static final String INSUFFICIENT_STOCK = "Yetersiz stok";
    
    // Status values
    public static final String STATUS_AVAILABLE = "AVAILABLE";
    public static final String STATUS_BORROWED = "BORROWED";
    public static final String STATUS_RESERVED = "RESERVED";
}
