package com.library.userservice.service.impl;

import com.library.userservice.dto.LoginRequest;
import com.library.userservice.dto.LoginResponse;
import com.library.userservice.dto.UserDTO;
import com.library.userservice.entity.User;
import com.library.userservice.repository.UserRepository;
import com.library.userservice.service.AuthService;
import com.library.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        return userService.login(loginRequest);
    }

    @Override
    public boolean authenticate(String email, String password) {
        return userService.authenticate(email, password);
    }

    @Override
    public UserDTO register(UserDTO userDTO) {
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("Bu e-posta adresi zaten kullanımda");
        }

        User user = User.builder()
                .email(userDTO.getEmail())
                .password(passwordEncoder.encode(userDTO.getPassword()))
                .build();

        user = userRepository.save(user);

        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .build();
    }
} 