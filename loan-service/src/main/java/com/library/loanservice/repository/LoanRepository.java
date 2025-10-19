package com.library.loanservice.repository;

import com.library.loanservice.entity.Loan;
import com.library.loanservice.entity.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByUserId(Long userId);
    List<Loan> findByBookId(Long bookId);
    List<Loan> findByStatus(LoanStatus status);
    List<Loan> findByStatusAndDueDateBefore(LoanStatus status, LocalDate date);
    List<Loan> findByDueDateBeforeAndStatus(LocalDate date, LoanStatus status);
    List<Loan> findByUserIdAndStatus(Long userId, LoanStatus status);
    long countByUserIdAndStatus(Long userId, LoanStatus status);
} 