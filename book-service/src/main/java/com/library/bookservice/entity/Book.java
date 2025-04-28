package com.library.bookservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Kitap adı boş olamaz")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Yazar adı boş olamaz")
    @Column(nullable = false)
    private String author;
    
    @NotBlank(message = "ISBN numarası boş olamaz")
    @Column(nullable = false, unique = true)
    private String isbn;
    
    @NotNull(message = "Yayın tarihi boş olamaz")
    @Column(name = "publication_date", nullable = false)
    private LocalDate publicationDate;
    
    @NotNull(message = "Stok miktarı boş olamaz")
    @Positive(message = "Stok miktarı pozitif bir sayı olmalıdır")
    @Column(nullable = false)
    private Integer stock;
    
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private BookStatus status = BookStatus.AVAILABLE;
    
    @NotNull(message = "Yayın yılı boş olamaz")
    @Positive(message = "Yayın yılı pozitif bir sayı olmalıdır")
    @Column(name = "publication_year", nullable = false)
    private Integer publicationYear;
    
    @NotNull(message = "Miktar boş olamaz")
    @Positive(message = "Miktar pozitif bir sayı olmalıdır")
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
} 