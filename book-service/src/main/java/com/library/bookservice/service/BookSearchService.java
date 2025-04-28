package com.library.bookservice.service;

import com.library.bookservice.dto.BookDTO;
import java.util.List;

public interface BookSearchService {
    List<BookDTO> searchBooksByTitle(String title);
    List<BookDTO> searchBooksByAuthor(String author);
} 