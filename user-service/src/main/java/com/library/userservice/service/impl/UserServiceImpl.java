package com.library.userservice.service.impl;

import com.library.userservice.constants.UserConstants;
import com.library.userservice.dto.LoginRequest;
import com.library.userservice.dto.LoginResponse;
import com.library.userservice.dto.UserDTO;
import com.library.userservice.entity.User;
import com.library.userservice.exception.UserAlreadyExistsException;
import com.library.userservice.exception.UserNotFoundException;
import com.library.userservice.repository.UserRepository;
import com.library.userservice.service.JwtService;
import com.library.userservice.service.UserService;
import com.library.userservice.util.UserConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        log.info("Creating new user with email: {}", userDTO.getEmail());
        
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            log.warn("User creation failed - email already exists: {}", userDTO.getEmail());
            throw new UserAlreadyExistsException(UserConstants.USER_ALREADY_EXISTS);
        }
        
        User user = UserConverter.convertToEntity(userDTO);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        
        User savedUser = userRepository.save(user);
        log.info("User created successfully with ID: {}", savedUser.getId());
        
        return UserConverter.convertToDTO(savedUser);
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        log.info("Attempting login for email: {}", loginRequest.getEmail());
        
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            User user = userRepository.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> new UserNotFoundException(UserConstants.USER_NOT_FOUND));

            UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .roles(UserConstants.ROLE_USER)
                    .build();

            String jwt = jwtService.generateToken(userDetails);
            
            log.info("Login successful for user: {}", user.getEmail());
            
            return LoginResponse.builder()
                    .token(jwt)
                    .email(user.getEmail())
                    .build();
        } catch (Exception e) {
            log.error("Login failed for email: {}", loginRequest.getEmail(), e);
            throw e;
        }
    }

    @Override
    public boolean authenticate(String email, String password) {
        log.info("Authenticating user with email: {}", email);
        
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(UserConstants.USER_NOT_FOUND));
        
        boolean isAuthenticated = passwordEncoder.matches(password, user.getPassword());
        log.info("Authentication result for user {}: {}", email, isAuthenticated);
        
        return isAuthenticated;
    }
} 