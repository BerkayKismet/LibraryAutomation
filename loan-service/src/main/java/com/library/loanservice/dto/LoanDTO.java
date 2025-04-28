package com.library.loanservice.dto;

import com.library.loanservice.entity.LoanStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanDTO {
    private Long id;
    
    @NotNull(message = "Kullanıcı ID'si boş olamaz")
    private Long userId;
    
    @NotNull(message = "Kitap ID'si boş olamaz")
    private Long bookId;
    
    @NotNull(message = "Ödünç alma tarihi boş olamaz")
    private LocalDate loanDate;
    
    private LocalDate dueDate;
    
    private LocalDate returnDate;
    
    private LoanStatus status;
    
    private Double fine;
} 