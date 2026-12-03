package com.library.book_service.service;

import com.library.book_service.dto.BookRequest;
import com.library.book_service.dto.BookResponse;
import com.library.book_service.dto.author.AuthorResponse;
import com.library.book_service.feign.AuthorClient;
import com.library.book_service.mapper.BookMapper;
import com.library.book_service.model.Book;
import com.library.book_service.repository.BookRepository;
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
    private final AuthorClient authorClient;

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
        AuthorResponse author = authorClient.getById(bookRequest.authorId());

        book.setCreatedAt(LocalDateTime.now());
        book.setAuthorId(author.id());
        book.setAuthorName(author.name());

        Book saved = repo.save(book);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public BookResponse update(Long id, BookRequest bookRequest) {
        Book book = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("book not found"));

        AuthorResponse author = authorClient.getById(bookRequest.authorId());

        book.setTitle(bookRequest.title());
        book.setDescription(bookRequest.description());
        book.setIsbn(bookRequest.isbn());
        book.setAuthorId(author.id());
        book.setAuthorName(author.name());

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
