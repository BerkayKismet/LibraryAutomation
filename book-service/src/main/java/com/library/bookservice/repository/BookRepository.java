package com.library.bookservice.repository;

import com.library.bookservice.entity.Book;
import com.library.bookservice.entity.BookStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);
    List<Book> findByCategoryIgnoreCase(String category);
    List<Book> findByPublisherContainingIgnoreCase(String publisher);
    List<Book> findByPublicationYear(Integer publicationYear);
    List<Book> findByIsbn(String isbn);
    List<Book> findByStatus(BookStatus status);
    List<Book> findByAvailableCopiesGreaterThan(Integer copies);
    
    @Query("SELECT b FROM Book b WHERE " +
           "(:title IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:author IS NULL OR LOWER(b.author) LIKE LOWER(CONCAT('%', :author, '%'))) AND " +
           "(:category IS NULL OR LOWER(b.category) LIKE LOWER(CONCAT('%', :category, '%'))) AND " +
           "(:publisher IS NULL OR LOWER(b.publisher) LIKE LOWER(CONCAT('%', :publisher, '%'))) AND " +
           "(:publicationYear IS NULL OR b.publicationYear = :publicationYear) AND " +
           "(:isbn IS NULL OR b.isbn = :isbn)")
    List<Book> findBooksWithFilters(@Param("title") String title, 
                                   @Param("author") String author,
                                   @Param("category") String category,
                                   @Param("publisher") String publisher,
                                   @Param("publicationYear") Integer publicationYear,
                                   @Param("isbn") String isbn);
    
    @Query("SELECT b FROM Book b ORDER BY b.rating DESC, b.ratingCount DESC")
    List<Book> findPopularBooks();
    
    boolean existsByIsbn(String isbn);
} 