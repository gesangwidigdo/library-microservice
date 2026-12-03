package com.library.author_service.service;

import com.library.author_service.dto.AuthorRequest;
import com.library.author_service.dto.AuthorResponse;
import com.library.author_service.mapper.AuthorMapper;
import com.library.author_service.model.Author;
import com.library.author_service.repository.AuthorRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository repo;
    private final AuthorMapper mapper;

    @Override
    public List<AuthorResponse> getAll() {
        return repo.findByDeletedAtIsNull().stream().map(mapper::toDto).toList();
    }

    @Override
    public AuthorResponse getById(Long id) {
        return repo.findByIdAndDeletedAtIsNull(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("author not found"));
    }

    @Override
    public AuthorResponse create(AuthorRequest authorRequest) {
        Author author = mapper.toEntity(authorRequest);
        author.setCreatedAt(LocalDateTime.now());
        Author saved = repo.save(author);
        return mapper.toDto(saved);
    }

    @Override
    public AuthorResponse update(Long id, AuthorRequest authorRequest) {
        Author author = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("author not found"));

        author.setName(authorRequest.name());
        author.setNationality(authorRequest.nationality());

        author.setUpdatedAt(LocalDateTime.now());

        Author updated = repo.save(author);

        return mapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        Author author = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("author not found"));

        author.setDeletedAt(LocalDateTime.now());
        repo.save(author);
    }
}
