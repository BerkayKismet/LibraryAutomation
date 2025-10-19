package com.library.frontend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final RestTemplate restTemplate;
    
    @Value("${user.service.url}")
    private String userServiceUrl;

    @Autowired
    public UserController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Object user) {
        return restTemplate.postForEntity(userServiceUrl + "/api/users/register", user, Object.class);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Object credentials) {
        return restTemplate.postForEntity(userServiceUrl + "/api/users/login", credentials, Object.class);
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        return restTemplate.getForEntity(userServiceUrl + "/api/users/profile", Object.class);
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestBody Object profile) {
        restTemplate.put(userServiceUrl + "/api/users/profile", profile);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/profile/password")
    public ResponseEntity<?> changePassword(@RequestBody Object passwordChange) {
        restTemplate.put(userServiceUrl + "/api/users/profile/password", passwordChange);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/books")
    public ResponseEntity<?> getUserBooks() {
        return restTemplate.getForEntity(userServiceUrl + "/api/users/books", Object.class);
    }
} 