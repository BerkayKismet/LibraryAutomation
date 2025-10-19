package com.library.loanservice.service.impl;

import com.library.loanservice.constants.LoanConstants;
import com.library.loanservice.dto.LoanDTO;
import com.library.loanservice.entity.Loan;
import com.library.loanservice.entity.LoanStatus;
import com.library.loanservice.exception.LoanLimitExceededException;
import com.library.loanservice.exception.LoanNotFoundException;
import com.library.loanservice.repository.LoanRepository;
import com.library.loanservice.service.LoanService;
import com.library.loanservice.service.LoanSearchService;
import com.library.loanservice.service.LoanManagementService;
import com.library.loanservice.util.LoanConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class LoanServiceImpl implements LoanService, LoanSearchService, LoanManagementService {
    private final LoanRepository loanRepository;
    private final RestClient bookServiceClient;
    private final RestClient userServiceClient;

    public LoanServiceImpl(LoanRepository loanRepository, RestClient.Builder restClientBuilder) {
        this.loanRepository = loanRepository;
        this.bookServiceClient = restClientBuilder.baseUrl(LoanConstants.BOOK_SERVICE_URL).build();
        this.userServiceClient = restClientBuilder.baseUrl(LoanConstants.USER_SERVICE_URL).build();
    }

    @Override
    public LoanDTO createLoan(LoanDTO loanDTO) {
        log.info("Creating loan for user ID: {} and book ID: {}", loanDTO.getUserId(), loanDTO.getBookId());
        
        validateUserExists(loanDTO.getUserId());
        validateBookAvailability(loanDTO.getBookId());
        validateLoanLimit(loanDTO.getUserId());

        Loan loan = LoanConverter.convertToEntity(loanDTO);
        loan.setStatus(LoanStatus.ACTIVE);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(LoanConstants.LOAN_DURATION_DAYS));

        updateBookStatus(loanDTO.getBookId(), "BORROWED");
        decreaseBookStock(loanDTO.getBookId());

        Loan savedLoan = loanRepository.save(loan);
        log.info("Loan created successfully with ID: {}", savedLoan.getId());
        
        return LoanConverter.convertToDTO(savedLoan);
    }
    
    private void validateUserExists(Long userId) {
        Boolean userExists = userServiceClient.get()
                .uri("/api/users/{id}/exists", userId)
                .retrieve()
                .body(Boolean.class);

        if (Boolean.FALSE.equals(userExists)) {
            log.warn("User not found for ID: {}", userId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, LoanConstants.USER_NOT_FOUND);
        }
    }
    
    private void validateBookAvailability(Long bookId) {
        Boolean isBookAvailable = bookServiceClient.get()
                .uri("/api/books/{id}/check-availability", bookId)
                .retrieve()
                .body(Boolean.class);

        if (Boolean.FALSE.equals(isBookAvailable)) {
            log.warn("Book not available for ID: {}", bookId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, LoanConstants.BOOK_NOT_AVAILABLE);
        }
    }
    
    private void validateLoanLimit(Long userId) {
        long activeLoans = loanRepository.countByUserIdAndStatus(userId, LoanStatus.ACTIVE);
        if (activeLoans >= LoanConstants.MAX_ACTIVE_LOANS) {
            log.warn("Loan limit exceeded for user ID: {}, active loans: {}", userId, activeLoans);
            throw new LoanLimitExceededException(LoanConstants.LOAN_LIMIT_EXCEEDED);
        }
    }
    
    private void updateBookStatus(Long bookId, String status) {
        bookServiceClient.put()
                .uri("/api/books/{id}/status", bookId)
                .body(status)
                .retrieve()
                .toBodilessEntity();
    }
    
    private void decreaseBookStock(Long bookId) {
        bookServiceClient.put()
                .uri("/api/books/{id}/decrease-stock", bookId)
                .retrieve()
                .toBodilessEntity();
    }

    @Override
    public LoanDTO getLoanById(Long id) {
        log.info("Retrieving loan with ID: {}", id);
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(LoanConstants.LOAN_NOT_FOUND + ": " + id));
        return LoanConverter.convertToDTO(loan);
    }

    @Override
    public LoanDTO updateLoan(Long id, LoanDTO loanDTO) {
        log.info("Updating loan with ID: {}", id);
        
        Loan existingLoan = loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(LoanConstants.LOAN_NOT_FOUND + ": " + id));
        
        existingLoan.setUserId(loanDTO.getUserId());
        existingLoan.setBookId(loanDTO.getBookId());
        existingLoan.setDueDate(loanDTO.getDueDate());
        
        Loan updatedLoan = loanRepository.save(existingLoan);
        log.info("Loan updated successfully with ID: {}", id);
        
        return LoanConverter.convertToDTO(updatedLoan);
    }

    @Override
    public void deleteLoan(Long id) {
        log.info("Deleting loan with ID: {}", id);
        
        if (!loanRepository.existsById(id)) {
            throw new LoanNotFoundException(LoanConstants.LOAN_NOT_FOUND + ": " + id);
        }
        
        loanRepository.deleteById(id);
        log.info("Loan deleted successfully with ID: {}", id);
    }

    @Override
    public List<LoanDTO> getLoansByUserId(Long userId) {
        log.info("Retrieving loans for user ID: {}", userId);
        return loanRepository.findByUserId(userId).stream()
                .map(LoanConverter::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanDTO> getLoansByBookId(Long bookId) {
        log.info("Retrieving loans for book ID: {}", bookId);
        return loanRepository.findByBookId(bookId).stream()
                .map(LoanConverter::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanDTO> getLoansByStatus(LoanStatus status) {
        log.info("Retrieving loans with status: {}", status);
        return loanRepository.findByStatus(status).stream()
                .map(LoanConverter::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanDTO> getOverdueLoans() {
        log.info("Retrieving overdue loans");
        return loanRepository.findByStatusAndDueDateBefore(LoanStatus.ACTIVE, LocalDate.now()).stream()
                .map(LoanConverter::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LoanDTO returnBook(Long loanId) {
        log.info("Returning book for loan ID: {}", loanId);
        
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, LoanConstants.LOAN_NOT_FOUND));

        if (loan.getStatus() != LoanStatus.ACTIVE) {
            log.warn("Attempt to return already returned book for loan ID: {}", loanId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, LoanConstants.BOOK_ALREADY_RETURNED);
        }

        loan.setStatus(LoanStatus.RETURNED);
        loan.setReturnDate(LocalDate.now());

        updateBookStatus(loan.getBookId(), "AVAILABLE");
        increaseBookStock(loan.getBookId());

        calculateFineIfOverdue(loan);

        Loan savedLoan = loanRepository.save(loan);
        log.info("Book returned successfully for loan ID: {}", loanId);
        
        return LoanConverter.convertToDTO(savedLoan);
    }
    
    private void increaseBookStock(Long bookId) {
        bookServiceClient.put()
                .uri("/api/books/{id}/increase-stock", bookId)
                .retrieve()
                .toBodilessEntity();
    }
    
    private void calculateFineIfOverdue(Loan loan) {
        if (loan.getReturnDate().isAfter(loan.getDueDate())) {
            long daysLate = loan.getDueDate().until(loan.getReturnDate()).getDays();
            double fine = daysLate * LoanConstants.DAILY_FINE_AMOUNT;
            loan.setFine(fine);
            log.info("Fine calculated for loan ID: {} - {} days late, fine: {} TL", 
                    loan.getId(), daysLate, fine);
        }
    }

    @Override
    public LoanDTO updateLoanStatus(Long id, LoanStatus status) {
        log.info("Updating loan status for ID: {} to status: {}", id, status);
        
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(LoanConstants.LOAN_NOT_FOUND + ": " + id));
        
        loan.setStatus(status);
        if (status == LoanStatus.RETURNED) {
            loan.setReturnDate(LocalDate.now());
        }
        
        Loan updatedLoan = loanRepository.save(loan);
        log.info("Loan status updated successfully for ID: {}", id);
        
        return LoanConverter.convertToDTO(updatedLoan);
    }
} 