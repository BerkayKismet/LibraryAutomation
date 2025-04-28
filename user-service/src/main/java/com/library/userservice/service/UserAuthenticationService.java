package com.library.userservice.service;

public interface UserAuthenticationService {
    boolean authenticate(String email, String password);
} 