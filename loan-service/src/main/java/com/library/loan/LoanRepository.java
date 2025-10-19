package com.library.loan;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByUserId(Long userId);
    List<Loan> findByBookId(Long bookId);
    List<Loan> findByStatus(String status);
    List<Loan> findByUserIdAndStatus(Long userId, String status);
    List<Loan> findByUserIdAndReturnDateIsNull(Long userId);
} 