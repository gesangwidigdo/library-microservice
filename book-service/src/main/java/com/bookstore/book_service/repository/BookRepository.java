package com.bookstore.book_service.repository;

import com.bookstore.book_service.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByDeletedAtIsNull();
    Optional<Book> findByIdAndDeletedAtIsNull(Long id);
}
