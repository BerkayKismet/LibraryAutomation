package com.library.bookservice.service.impl;

import com.library.bookservice.constants.BookConstants;
import com.library.bookservice.dto.BookDTO;
import com.library.bookservice.entity.Book;
import com.library.bookservice.exception.BookNotFoundException;
import com.library.bookservice.exception.BookNotAvailableException;
import com.library.bookservice.repository.BookRepository;
import com.library.bookservice.repository.ReservationRepository;
import com.library.bookservice.service.BookService;
import com.library.bookservice.util.BookConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;

    @Override
    public BookDTO createBook(BookDTO bookDTO) {
        log.info("Creating new book: {}", bookDTO.getTitle());
        Book book = BookConverter.convertToEntity(bookDTO);
        Book savedBook = bookRepository.save(book);
        log.info("Book created successfully with ID: {}", savedBook.getId());
        return BookConverter.convertToDTO(savedBook, reservationRepository);
    }

    @Override
    public BookDTO updateBook(Long id, BookDTO bookDTO) {
        log.info("Updating book with ID: {}", id);
        
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(BookConstants.BOOK_NOT_FOUND + ": " + id));

        updateBookFields(existingBook, bookDTO);
        Book updatedBook = bookRepository.save(existingBook);
        log.info("Book updated successfully with ID: {}", id);
        
        return BookConverter.convertToDTO(updatedBook, reservationRepository);
    }
    
    private void updateBookFields(Book book, BookDTO bookDTO) {
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setPublisher(bookDTO.getPublisher());
        book.setPublicationYear(bookDTO.getPublicationYear());
        book.setCategory(bookDTO.getCategory());
        book.setDescription(bookDTO.getDescription());
        book.setTotalCopies(bookDTO.getTotalCopies());
        book.setAvailableCopies(bookDTO.getAvailableCopies());
    }

    @Override
    public List<BookDTO> getAllBooks() {
        log.info("Retrieving all books");
        return bookRepository.findAll().stream()
                .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO getBookById(Long id) {
        log.info("Retrieving book with ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(BookConstants.BOOK_NOT_FOUND + ": " + id));
        return BookConverter.convertToDTO(book, reservationRepository);
    }

    @Override
    public List<BookDTO> searchBooks(String keyword) {
        log.info("Searching books with keyword: {}", keyword);
        if (keyword != null) {
            return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword)
                    .stream()
                    .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                    .collect(Collectors.toList());
        }
        return getAllBooks();
    }

    @Override
    public List<BookDTO> searchBooksByTitle(String title) {
        log.info("Searching books by title: {}", title);
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> searchBooksByAuthor(String author) {
        log.info("Searching books by author: {}", author);
        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> searchBooksWithFilters(String title, String author, String category, 
                                               String publisher, Integer publicationYear, String isbn) {
        log.info("Searching books with filters - title: {}, author: {}, category: {}", title, author, category);
        return bookRepository.findBooksWithFilters(title, author, category, publisher, publicationYear, isbn)
                .stream()
                .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> getPopularBooks() {
        log.info("Retrieving popular books");
        return bookRepository.findPopularBooks()
                .stream()
                .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> getBooksByCategory(String category) {
        log.info("Retrieving books by category: {}", category);
        return bookRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(book -> BookConverter.convertToDTO(book, reservationRepository))
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO updateBookRating(Long bookId, Double rating) {
        log.info("Updating book rating for book ID: {} with rating: {}", bookId, rating);
        
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(BookConstants.BOOK_NOT_FOUND + ": " + bookId));

        double totalRating = book.getRating() * book.getRatingCount() + rating;
        book.setRatingCount(book.getRatingCount() + 1);
        book.setRating(totalRating / book.getRatingCount());

        Book updatedBook = bookRepository.save(book);
        log.info("Book rating updated successfully for book ID: {}", bookId);
        
        return BookConverter.convertToDTO(updatedBook, reservationRepository);
    }

    @Override
    public void decreaseBookStock(Long bookId) {
        log.info("Decreasing stock for book ID: {}", bookId);
        
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(BookConstants.BOOK_NOT_FOUND + ": " + bookId));
        
        if (book.getAvailableCopies() > 0) {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
            bookRepository.save(book);
            log.info("Stock decreased for book ID: {}, new available copies: {}", bookId, book.getAvailableCopies());
        } else {
            log.warn("Cannot decrease stock for book ID: {} - no available copies", bookId);
            throw new BookNotAvailableException(BookConstants.BOOK_NOT_AVAILABLE);
        }
    }

    @Override
    public void increaseBookStock(Long bookId) {
        log.info("Increasing stock for book ID: {}", bookId);
        
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(BookConstants.BOOK_NOT_FOUND + ": " + bookId));
        
        if (book.getAvailableCopies() < book.getTotalCopies()) {
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            bookRepository.save(book);
            log.info("Stock increased for book ID: {}, new available copies: {}", bookId, book.getAvailableCopies());
        } else {
            log.warn("Cannot increase stock for book ID: {} - already at maximum", bookId);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isBookAvailable(Long bookId) {
        log.info("Checking availability for book ID: {}", bookId);
        Book book = bookRepository.findById(bookId).orElse(null);
        boolean isAvailable = book != null && book.getAvailableCopies() > 0;
        log.info("Book ID: {} availability: {}", bookId, isAvailable);
        return isAvailable;
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        log.info("Retrieving all book categories");
        return bookRepository.findAll()
                .stream()
                .map(Book::getCategory)
                .filter(category -> category != null && !category.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }
} 