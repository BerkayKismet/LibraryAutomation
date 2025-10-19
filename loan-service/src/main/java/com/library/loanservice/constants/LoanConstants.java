package com.library.loanservice.constants;

public final class LoanConstants {
    
    private LoanConstants() {
        // Utility class - prevent instantiation
    }
    
    // Loan limits
    public static final int MAX_ACTIVE_LOANS = 3;
    public static final int LOAN_DURATION_DAYS = 14;
    
    // Fine calculation
    public static final double DAILY_FINE_AMOUNT = 1.0;
    
    // Error messages
    public static final String USER_NOT_FOUND = "Kullanıcı bulunamadı";
    public static final String BOOK_NOT_AVAILABLE = "Kitap şu anda müsait değil";
    public static final String LOAN_LIMIT_EXCEEDED = "Maksimum ödünç alma limitine ulaştınız";
    public static final String LOAN_NOT_FOUND = "Ödünç kaydı bulunamadı";
    public static final String BOOK_ALREADY_RETURNED = "Bu kitap zaten iade edilmiş";
    
    // Service URLs
    public static final String BOOK_SERVICE_URL = "http://book-service";
    public static final String USER_SERVICE_URL = "http://user-service";
}
