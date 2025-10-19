package com.library.loan.service.impl;

import com.library.loan.dto.LoanResponse;
import com.library.loan.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {
    @Override
    public LoanResponse createLoan(Long userId, Long bookId, int loanDays) {
        LocalDateTime now = LocalDateTime.now();
        return LoanResponse.builder()
                .userId(userId)
                .bookId(bookId)
                .loanDate(now)
                .dueDate(now.plusDays(loanDays))
                .status("ACTIVE")
                .build();
    }
} 