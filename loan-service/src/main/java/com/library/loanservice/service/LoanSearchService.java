package com.library.loanservice.service;

import com.library.loanservice.dto.LoanDTO;
import com.library.loanservice.entity.LoanStatus;
import java.util.List;

public interface LoanSearchService {
    List<LoanDTO> getLoansByUserId(Long userId);
    List<LoanDTO> getLoansByBookId(Long bookId);
    List<LoanDTO> getLoansByStatus(LoanStatus status);
    List<LoanDTO> getOverdueLoans();
} 