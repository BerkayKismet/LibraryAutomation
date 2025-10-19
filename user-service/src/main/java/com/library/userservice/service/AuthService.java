package com.library.userservice.service;

import com.library.userservice.dto.LoginRequest;
import com.library.userservice.dto.LoginResponse;
import com.library.userservice.dto.UserDTO;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);
    UserDTO register(UserDTO userDTO);
    boolean authenticate(String email, String password);
} 