package com.bookstore.book_service.service;

import com.bookstore.book_service.dto.BookRequest;
import com.bookstore.book_service.dto.BookResponse;

import java.util.List;

public interface BookService {
    List<BookResponse> getAll();
    BookResponse getById(Long id);
    BookResponse create(BookRequest bookRequest);
    BookResponse update(Long id, BookRequest bookRequest);
    void delete(Long id);
}
