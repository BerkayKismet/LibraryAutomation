package com.library.frontend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final RestTemplate restTemplate;
    
    @Value("${loan.service.url}")
    private String loanServiceUrl;

    @Autowired
    public LoanController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<?> getAllLoans() {
        return restTemplate.getForEntity(loanServiceUrl + "/api/loans", Object.class);
    }

    @GetMapping("/active")
    public ResponseEntity<?> getActiveLoans() {
        return restTemplate.getForEntity(loanServiceUrl + "/api/loans/active", Object.class);
    }

    @PostMapping
    public ResponseEntity<?> createLoan(@RequestBody Object loan) {
        return restTemplate.postForEntity(loanServiceUrl + "/api/loans", loan, Object.class);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<?> returnLoan(@PathVariable Long id) {
        restTemplate.put(loanServiceUrl + "/api/loans/" + id + "/return", null);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserLoans(@PathVariable Long userId) {
        return restTemplate.getForEntity(loanServiceUrl + "/api/loans/user/" + userId, Object.class);
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<?> getBookLoans(@PathVariable Long bookId) {
        return restTemplate.getForEntity(loanServiceUrl + "/api/loans/book/" + bookId, Object.class);
    }
} 