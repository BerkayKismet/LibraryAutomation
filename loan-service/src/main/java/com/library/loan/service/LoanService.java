package com.library.loan.service;

import com.library.loan.dto.LoanResponse;

public interface LoanService {
    LoanResponse createLoan(Long userId, Long bookId, int loanDays);
} 