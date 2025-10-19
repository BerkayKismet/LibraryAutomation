package com.library.loanservice.service;

import com.library.loanservice.dto.LoanDTO;
import com.library.loanservice.entity.LoanStatus;
import java.util.List;

public interface LoanService {
    LoanDTO createLoan(LoanDTO loanDTO);
    LoanDTO getLoanById(Long id);
    LoanDTO updateLoan(Long id, LoanDTO loanDTO);
    void deleteLoan(Long id);
    List<LoanDTO> getLoansByUserId(Long userId);
    List<LoanDTO> getLoansByBookId(Long bookId);
    List<LoanDTO> getLoansByStatus(LoanStatus status);
    List<LoanDTO> getOverdueLoans();
    LoanDTO returnBook(Long loanId);
    LoanDTO updateLoanStatus(Long id, LoanStatus status);
} 