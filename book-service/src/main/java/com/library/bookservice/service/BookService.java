package com.library.bookservice.service;

import com.library.bookservice.dto.BookDTO;
import java.util.List;

public interface BookService {
    BookDTO createBook(BookDTO bookDTO);
    BookDTO updateBook(Long id, BookDTO bookDTO);
    List<BookDTO> getAllBooks();
    BookDTO getBookById(Long id);
    List<BookDTO> searchBooks(String keyword);
    List<BookDTO> searchBooksByTitle(String title);
    List<BookDTO> searchBooksByAuthor(String author);
    List<BookDTO> searchBooksWithFilters(String title, String author, String category, 
                                         String publisher, Integer publicationYear, String isbn);
    List<BookDTO> getPopularBooks();
    List<BookDTO> getBooksByCategory(String category);
    BookDTO updateBookRating(Long bookId, Double rating);
    void decreaseBookStock(Long bookId);
    void increaseBookStock(Long bookId);
    boolean isBookAvailable(Long bookId);
    List<String> getAllCategories();
} 