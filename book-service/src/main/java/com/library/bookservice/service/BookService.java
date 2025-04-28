package com.library.bookservice.service;

import com.library.bookservice.dto.BookDTO;
import com.library.bookservice.entity.BookStatus;

import java.util.List;

public interface BookService {
    BookDTO createBook(BookDTO bookDTO);
    BookDTO getBookById(Long id);
    BookDTO getBookByIsbn(String isbn);
    List<BookDTO> getAllBooks();
    List<BookDTO> searchBooks(String keyword);
    BookDTO updateBook(Long id, BookDTO bookDTO);
    void deleteBook(Long id);
    BookDTO updateBookStatus(Long id, BookStatus status);
    BookDTO updateStock(Long id, int stock);
} 