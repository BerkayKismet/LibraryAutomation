package com.library.userservice.service;

import com.library.userservice.dto.LoginRequest;
import com.library.userservice.dto.LoginResponse;
import com.library.userservice.dto.UserDTO;

public interface UserService {
    UserDTO createUser(UserDTO userDTO);
    LoginResponse login(LoginRequest loginRequest);
    boolean authenticate(String email, String password);
} 