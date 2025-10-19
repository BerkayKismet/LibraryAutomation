package com.library.loanservice.util;

import com.library.loanservice.dto.LoanDTO;
import com.library.loanservice.entity.Loan;

public final class LoanConverter {
    
    private LoanConverter() {
        // Utility class - prevent instantiation
    }
    
    public static Loan convertToEntity(LoanDTO loanDTO) {
        Loan loan = new Loan();
        loan.setUserId(loanDTO.getUserId());
        loan.setBookId(loanDTO.getBookId());
        loan.setLoanDate(loanDTO.getLoanDate());
        loan.setDueDate(loanDTO.getDueDate());
        loan.setReturnDate(loanDTO.getReturnDate());
        loan.setStatus(loanDTO.getStatus());
        loan.setFine(loanDTO.getFine());
        return loan;
    }
    
    public static LoanDTO convertToDTO(Loan loan) {
        LoanDTO loanDTO = new LoanDTO();
        loanDTO.setId(loan.getId());
        loanDTO.setUserId(loan.getUserId());
        loanDTO.setBookId(loan.getBookId());
        loanDTO.setLoanDate(loan.getLoanDate());
        loanDTO.setDueDate(loan.getDueDate());
        loanDTO.setReturnDate(loan.getReturnDate());
        loanDTO.setStatus(loan.getStatus());
        loanDTO.setFine(loan.getFine());
        return loanDTO;
    }
}
