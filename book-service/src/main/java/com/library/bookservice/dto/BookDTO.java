package com.library.bookservice.dto;

import com.library.bookservice.entity.BookStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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
    
    @NotBlank(message = "ISBN numarası boş olamaz")
    private String isbn;
    
    @NotNull(message = "Yayın tarihi boş olamaz")
    private LocalDate publicationDate;
    
    @NotNull(message = "Stok miktarı boş olamaz")
    @Positive(message = "Stok miktarı pozitif bir sayı olmalıdır")
    private Integer stock;
    
    private String description;
    
    private BookStatus status;

    @NotNull(message = "Yayın yılı boş olamaz")
    @Positive(message = "Yayın yılı pozitif bir sayı olmalıdır")
    private Integer publicationYear;

    @NotNull(message = "Miktar boş olamaz")
    @Positive(message = "Miktar pozitif bir sayı olmalıdır")
    private Integer quantity;
} 