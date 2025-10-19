package com.library.loan;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final RestTemplate restTemplate;

    public LoanService(LoanRepository loanRepository, RestTemplate restTemplate) {
        this.loanRepository = loanRepository;
        this.restTemplate = restTemplate;
    }

    public Loan borrowBook(Long userId, Long bookId) {
        // Kitabın müsait olup olmadığını kontrol et
        Boolean isBookAvailable = restTemplate.getForObject(
            "http://book-service/api/books/{bookId}/available",
            Boolean.class,
            bookId
        );

        if (isBookAvailable == null || !isBookAvailable) {
            throw new RuntimeException("Kitap müsait değil");
        }

        Loan loan = new Loan();
        loan.setUserId(userId);
        loan.setBookId(bookId);
        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Ödünç kaydı bulunamadı"));

        loan.setReturnDate(LocalDateTime.now());
        return loanRepository.save(loan);
    }

    public List<Loan> getUserLoans(Long userId) {
        return loanRepository.findByUserId(userId);
    }

    public List<Loan> getActiveLoans(Long userId) {
        return loanRepository.findByUserIdAndReturnDateIsNull(userId);
    }
} 