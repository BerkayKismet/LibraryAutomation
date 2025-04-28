package com.library.bookservice.service;

import com.library.bookservice.dto.BookDTO;
import com.library.bookservice.entity.BookStatus;

public interface BookInventoryService {
    BookDTO updateBookStatus(Long id, BookStatus status);
    BookDTO updateStock(Long id, int stock);
} 