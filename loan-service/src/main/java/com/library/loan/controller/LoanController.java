package com.library.loan.controller;

import com.library.loan.dto.LoanRequest;
import com.library.loan.dto.LoanResponse;
import com.library.loan.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService loanService;

    @PostMapping
    public ResponseEntity<LoanResponse> createLoan(@RequestBody LoanRequest request) {
        return ResponseEntity.ok(loanService.createLoan(request.getUserId(), request.getBookId(), request.getLoanDays()));
    }
} 