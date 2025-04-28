package com.library.bookservice.service.impl;

import com.library.bookservice.dto.BookDTO;
import com.library.bookservice.entity.Book;
import com.library.bookservice.entity.BookStatus;
import com.library.bookservice.repository.BookRepository;
import com.library.bookservice.service.BookService;
import com.library.bookservice.service.BookSearchService;
import com.library.bookservice.service.BookInventoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class BookServiceImpl implements BookService, BookSearchService, BookInventoryService {

    private final BookRepository bookRepository;

    @Override
    public BookDTO createBook(BookDTO bookDTO) {
        Book book = convertToEntity(bookDTO);
        book.setStatus(BookStatus.AVAILABLE);
        return convertToDTO(bookRepository.save(book));
    }

    @Override
    public BookDTO getBookById(Long id) {
        return convertToDTO(bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kitap bulunamadı: " + id)));
    }

    @Override
    public BookDTO getBookByIsbn(String isbn) {
        return convertToDTO(bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new EntityNotFoundException("Kitap bulunamadı: " + isbn)));
    }

    @Override
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> searchBooks(String keyword) {
        if (keyword != null) {
            return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword)
                    .stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
        return getAllBooks();
    }

    @Override
    public List<BookDTO> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO updateBook(Long id, BookDTO bookDTO) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kitap bulunamadı: " + id));

        existingBook.setTitle(bookDTO.getTitle());
        existingBook.setAuthor(bookDTO.getAuthor());
        existingBook.setIsbn(bookDTO.getIsbn());
        existingBook.setPublicationDate(bookDTO.getPublicationDate());
        existingBook.setStock(bookDTO.getStock());
        existingBook.setDescription(bookDTO.getDescription());
        existingBook.setPublicationYear(bookDTO.getPublicationYear());
        existingBook.setQuantity(bookDTO.getQuantity());

        return convertToDTO(bookRepository.save(existingBook));
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new EntityNotFoundException("Kitap bulunamadı: " + id);
        }
        bookRepository.deleteById(id);
    }

    @Override
    public BookDTO updateBookStatus(Long id, BookStatus status) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kitap bulunamadı: " + id));
        book.setStatus(status);
        return convertToDTO(bookRepository.save(book));
    }

    @Override
    public BookDTO updateStock(Long id, int stock) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kitap bulunamadı: " + id));
        book.setStock(stock);
        return convertToDTO(bookRepository.save(book));
    }

    private Book convertToEntity(BookDTO bookDTO) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setPublicationDate(bookDTO.getPublicationDate());
        book.setStock(bookDTO.getStock());
        book.setDescription(bookDTO.getDescription());
        book.setPublicationYear(bookDTO.getPublicationYear());
        book.setQuantity(bookDTO.getQuantity());
        return book;
    }

    private BookDTO convertToDTO(Book book) {
        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .publicationDate(book.getPublicationDate())
                .stock(book.getStock())
                .description(book.getDescription())
                .publicationYear(book.getPublicationYear())
                .quantity(book.getQuantity())
                .status(book.getStatus())
                .build();
    }
} 