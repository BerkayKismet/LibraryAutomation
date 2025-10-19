package com.library.bookservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
    
    private String isbn;
    
    private String publisher;
    
    private Integer publicationYear;
    
    private String category;
    
    private String description;
    
    @NotNull
    @Builder.Default
    private Integer totalCopies = 1;
    
    @NotNull
    @Builder.Default
    private Integer availableCopies = 1;
    
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private BookStatus status = BookStatus.AVAILABLE;
    
    @Builder.Default
    private Double rating = 0.0;
    
    @Builder.Default
    private Integer ratingCount = 0;
} 