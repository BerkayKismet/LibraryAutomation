package com.library.userservice.constants;

public final class UserConstants {
    
    private UserConstants() {
        // Utility class - prevent instantiation
    }
    
    // Error messages
    public static final String USER_NOT_FOUND = "Kullanıcı bulunamadı";
    public static final String USER_ALREADY_EXISTS = "Bu e-posta adresi zaten kullanılıyor";
    public static final String INVALID_CREDENTIALS = "Geçersiz kimlik bilgileri";
    public static final String ACCOUNT_DISABLED = "Hesap devre dışı bırakılmış";
    public static final String ACCOUNT_LOCKED = "Hesap kilitlenmiş";
    
    // JWT settings - Moved to application.properties for security
    // JWT_SECRET and JWT_VALIDITY are now configured via environment variables
    
    // Role names
    public static final String ROLE_USER = "USER";
    public static final String ROLE_ADMIN = "ADMIN";
}
