package com.library.author_service.service;

import com.library.author_service.dto.AuthorRequest;
import com.library.author_service.dto.AuthorResponse;

import java.util.List;

public interface AuthorService {
    List<AuthorResponse> getAll();
    AuthorResponse getById(Long id);
    AuthorResponse create(AuthorRequest authorRequest);
    AuthorResponse update(Long id, AuthorRequest authorRequest);
    void delete(Long id);
}
