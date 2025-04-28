package com.library.loanservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Loan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Kullanıcı ID'si boş olamaz")
    private Long userId;
    
    @NotNull(message = "Kitap ID'si boş olamaz")
    private Long bookId;
    
    @NotNull(message = "Ödünç alma tarihi boş olamaz")
    private LocalDate loanDate;
    
    private LocalDate dueDate;
    
    private LocalDate returnDate;
    
    @Enumerated(EnumType.STRING)
    private LoanStatus status = LoanStatus.ACTIVE;
    
    private Double fine;
} 