package com.library.bookservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {
    private Long id;
    
    @NotBlank(message = "Kitap adı boş olamaz")
    private String title;
    
    @NotBlank(message = "Yazar adı boş olamaz")
    private String author;
    
    private String isbn;
    private String publisher;
    private Integer publicationYear;
    private String category;
    private String description;
    private Integer totalCopies;
    private Integer availableCopies;
    private String status;
    private Double rating;
    private Integer ratingCount;
    private Boolean canReserve;
    private Integer activeReservations;
} 