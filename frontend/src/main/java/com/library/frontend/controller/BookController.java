package com.library.frontend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final RestTemplate restTemplate;
    
    @Value("${book.service.url}")
    private String bookServiceUrl;

    @Autowired
    public BookController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return restTemplate.getForEntity(bookServiceUrl + "/api/books", Object.class);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        return restTemplate.getForEntity(bookServiceUrl + "/api/books/" + id, Object.class);
    }

    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Object book) {
        return restTemplate.postForEntity(bookServiceUrl + "/api/books", book, Object.class);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Object book) {
        restTemplate.put(bookServiceUrl + "/api/books/" + id, book);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        restTemplate.delete(bookServiceUrl + "/api/books/" + id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchBooks(@RequestParam String keyword) {
        return restTemplate.getForEntity(bookServiceUrl + "/api/books/search?keyword=" + keyword, Object.class);
    }
} 