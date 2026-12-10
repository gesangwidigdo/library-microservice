package com.library.catalogue_service.service.book;

import com.library.catalogue_service.dto.book.BookRequest;
import com.library.catalogue_service.dto.book.BookResponse;
import com.library.catalogue_service.mapper.BookMapper;
import com.library.catalogue_service.model.Author;
import com.library.catalogue_service.model.Book;
import com.library.catalogue_service.repository.AuthorRepository;
import com.library.catalogue_service.repository.BookRepository;
import com.library.catalogue_service.service.BaseServiceImpl;
import jakarta.ws.rs.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookServiceImpl
        extends BaseServiceImpl<Book, BookResponse, BookRequest, Long>
        implements BookService
{
    private final AuthorRepository authorRepo;
    public BookServiceImpl(BookRepository repo, BookMapper mapper, AuthorRepository authorRepo) {
        super(repo, mapper);
        this.authorRepo = authorRepo;
    }

    @Override
    protected void beforeCreate(Book book, BookRequest request) {
        book.setAuthors(resolveAuthor(request.authorIds()));
    }

    @Override
    protected void beforeUpdate(Book book, BookRequest request) {
        if (request.authorIds() != null) {
            book.getAuthors().clear();
            book.getAuthors().addAll(resolveAuthor(request.authorIds()));
        }
    }

    private Set<Author> resolveAuthor(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) return new HashSet<>();

        List<Author> found = authorRepo.findAllById(ids).stream()
                .filter(a -> a.getDeletedAt() == null)
                .toList();

        if (found.size() != ids.size()) {
            throw new NotFoundException("there's invalid author");
        }
        return new HashSet<>(found);
    }
}
