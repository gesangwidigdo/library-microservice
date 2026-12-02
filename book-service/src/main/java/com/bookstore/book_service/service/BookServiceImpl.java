package com.bookstore.book_service.service;

import com.bookstore.book_service.dto.BookRequest;
import com.bookstore.book_service.dto.BookResponse;
import com.bookstore.book_service.mapper.BookMapper;
import com.bookstore.book_service.model.Book;
import com.bookstore.book_service.repository.BookRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository repo;
    private final BookMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getAll() {
        return repo.findByDeletedAtIsNull().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getById(Long id) {
        return repo.findByIdAndDeletedAtIsNull(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("book not found"));
    }

    @Override
    @Transactional
    public BookResponse create(BookRequest bookRequest) {
        Book book = mapper.toEntity(bookRequest);
        book.setCreatedAt(LocalDateTime.now());
        Book saved = repo.save(book);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public BookResponse update(Long id, BookRequest bookRequest) {
        Book book = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("book not found"));
        book.setTitle(bookRequest.title());
        book.setDescription(bookRequest.description());
        book.setIsbn(bookRequest.isbn());
        book.setAuthor(bookRequest.author());

        book.setUpdatedAt(LocalDateTime.now());

        Book updated = repo.save(book);

        return mapper.toDto(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Book book = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("book not found"));

        book.setDeletedAt(LocalDateTime.now());
        repo.save(book);
    }
}
