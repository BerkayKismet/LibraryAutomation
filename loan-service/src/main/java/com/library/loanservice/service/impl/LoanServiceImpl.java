package com.library.loanservice.service.impl;

import com.library.loanservice.dto.LoanDTO;
import com.library.loanservice.entity.Loan;
import com.library.loanservice.entity.LoanStatus;
import com.library.loanservice.repository.LoanRepository;
import com.library.loanservice.service.LoanService;
import com.library.loanservice.service.LoanSearchService;
import com.library.loanservice.service.LoanManagementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LoanServiceImpl implements LoanService, LoanSearchService, LoanManagementService {
    private final LoanRepository loanRepository;

    public LoanServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public LoanDTO createLoan(LoanDTO loanDTO) {
        Loan loan = convertToEntity(loanDTO);
        loan.setStatus(LoanStatus.ACTIVE);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(14)); // 2 haftalık ödünç alma süresi
        loan = loanRepository.save(loan);
        return convertToDTO(loan);
    }

    @Override
    public LoanDTO getLoanById(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ödünç kaydı bulunamadı: " + id));
        return convertToDTO(loan);
    }

    @Override
    public LoanDTO updateLoan(Long id, LoanDTO loanDTO) {
        Loan existingLoan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ödünç kaydı bulunamadı: " + id));
        
        existingLoan.setUserId(loanDTO.getUserId());
        existingLoan.setBookId(loanDTO.getBookId());
        existingLoan.setDueDate(loanDTO.getDueDate());
        
        Loan updatedLoan = loanRepository.save(existingLoan);
        return convertToDTO(updatedLoan);
    }

    @Override
    public void deleteLoan(Long id) {
        if (!loanRepository.existsById(id)) {
            throw new RuntimeException("Ödünç kaydı bulunamadı: " + id);
        }
        loanRepository.deleteById(id);
    }

    @Override
    public List<LoanDTO> getLoansByUserId(Long userId) {
        return loanRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanDTO> getLoansByBookId(Long bookId) {
        return loanRepository.findByBookId(bookId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanDTO> getLoansByStatus(LoanStatus status) {
        return loanRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanDTO> getOverdueLoans() {
        return loanRepository.findByStatusAndDueDateBefore(LoanStatus.ACTIVE, LocalDate.now()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LoanDTO returnBook(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ödünç kaydı bulunamadı: " + id));
        
        loan.setStatus(LoanStatus.RETURNED);
        loan.setReturnDate(LocalDate.now());
        
        Loan updatedLoan = loanRepository.save(loan);
        return convertToDTO(updatedLoan);
    }

    @Override
    public LoanDTO updateLoanStatus(Long id, LoanStatus status) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ödünç kaydı bulunamadı: " + id));
        
        loan.setStatus(status);
        if (status == LoanStatus.RETURNED) {
            loan.setReturnDate(LocalDate.now());
        }
        
        Loan updatedLoan = loanRepository.save(loan);
        return convertToDTO(updatedLoan);
    }

    private Loan convertToEntity(LoanDTO loanDTO) {
        Loan loan = new Loan();
        loan.setUserId(loanDTO.getUserId());
        loan.setBookId(loanDTO.getBookId());
        loan.setLoanDate(loanDTO.getLoanDate());
        loan.setDueDate(loanDTO.getDueDate());
        loan.setReturnDate(loanDTO.getReturnDate());
        loan.setStatus(loanDTO.getStatus());
        return loan;
    }

    private LoanDTO convertToDTO(Loan loan) {
        LoanDTO loanDTO = new LoanDTO();
        loanDTO.setId(loan.getId());
        loanDTO.setUserId(loan.getUserId());
        loanDTO.setBookId(loan.getBookId());
        loanDTO.setLoanDate(loan.getLoanDate());
        loanDTO.setDueDate(loan.getDueDate());
        loanDTO.setReturnDate(loan.getReturnDate());
        loanDTO.setStatus(loan.getStatus());
        return loanDTO;
    }
} 