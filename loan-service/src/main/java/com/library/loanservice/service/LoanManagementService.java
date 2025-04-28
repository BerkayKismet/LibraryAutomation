package com.library.loanservice.service;

import com.library.loanservice.dto.LoanDTO;
import com.library.loanservice.entity.LoanStatus;

public interface LoanManagementService {
    LoanDTO returnBook(Long id);
    LoanDTO updateLoanStatus(Long id, LoanStatus status);
} 