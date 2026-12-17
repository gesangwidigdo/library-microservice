package com.library.catalogue_service.service.copy;

import com.library.catalogue_service.dto.copy.CopyRequest;
import com.library.catalogue_service.dto.copy.CopyResponse;
import com.library.catalogue_service.mapper.CopyMapper;
import com.library.catalogue_service.model.Book;
import com.library.catalogue_service.model.Copy;
import com.library.catalogue_service.repository.BookRepository;
import com.library.catalogue_service.repository.CopyRepository;
import com.library.catalogue_service.service.BaseServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CopyServiceImpl
        extends BaseServiceImpl<Copy, CopyResponse, CopyRequest, Long>
        implements CopyService
{
    private final CopyRepository repo;
    private final BookRepository bookRepo;
    public CopyServiceImpl(CopyRepository repo, CopyMapper mapper, BookRepository bookRepo) {
        super(repo, mapper);
        this.bookRepo = bookRepo;
        this.repo = repo;
    }

    @Override
    protected void beforeCreate(Copy copy, CopyRequest request) {
        copy.setBook(resolveBook(request.bookId()));
    }

    @Override
    protected void beforeUpdate(Copy copy, CopyRequest request) {
        if (request.bookId() != null) {
            copy.setBook(resolveBook(request.bookId()));
        }
    }

    private Book resolveBook(Long id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "book_id is required");
        }

        return bookRepo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "book not found"));
    }
}
