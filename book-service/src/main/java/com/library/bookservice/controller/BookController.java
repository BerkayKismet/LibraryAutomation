package com.library.bookservice.controller;

import com.library.bookservice.dto.BookDTO;
import com.library.bookservice.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@Valid @RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(bookService.createBook(bookDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id, @Valid @RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(bookService.updateBook(id, bookDTO));
    }

    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<BookDTO>> searchBooks(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(bookService.searchBooks(keyword));
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<BookDTO>> searchBooksByTitle(@RequestParam String title) {
        return ResponseEntity.ok(bookService.searchBooksByTitle(title));
    }

    @GetMapping("/search/author")
    public ResponseEntity<List<BookDTO>> searchBooksByAuthor(@RequestParam String author) {
        return ResponseEntity.ok(bookService.searchBooksByAuthor(author));
    }

    @GetMapping("/search/filters")
    public ResponseEntity<List<BookDTO>> searchBooksWithFilters(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String publisher,
            @RequestParam(required = false) Integer publicationYear,
            @RequestParam(required = false) String isbn) {
        return ResponseEntity.ok(bookService.searchBooksWithFilters(title, author, category, publisher, publicationYear, isbn));
    }

    @GetMapping("/popular")
    public ResponseEntity<List<BookDTO>> getPopularBooks() {
        return ResponseEntity.ok(bookService.getPopularBooks());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<BookDTO>> getBooksByCategory(@PathVariable String category) {
        return ResponseEntity.ok(bookService.getBooksByCategory(category));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        return ResponseEntity.ok(bookService.getAllCategories());
    }

    @PutMapping("/{id}/rating")
    public ResponseEntity<BookDTO> updateBookRating(@PathVariable Long id, @RequestParam Double rating) {
        return ResponseEntity.ok(bookService.updateBookRating(id, rating));
    }

    @PutMapping("/{id}/decrease-stock")
    public ResponseEntity<Void> decreaseBookStock(@PathVariable Long id) {
        bookService.decreaseBookStock(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/increase-stock")
    public ResponseEntity<Void> increaseBookStock(@PathVariable Long id) {
        bookService.increaseBookStock(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/check-availability")
    public ResponseEntity<Boolean> checkBookAvailability(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.isBookAvailable(id));
    }
} 