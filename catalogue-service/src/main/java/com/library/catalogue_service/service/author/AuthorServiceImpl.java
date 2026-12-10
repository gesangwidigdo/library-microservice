package com.library.catalogue_service.service.author;

import com.library.catalogue_service.dto.author.AuthorRequest;
import com.library.catalogue_service.dto.author.AuthorResponse;
import com.library.catalogue_service.mapper.AuthorMapper;
import com.library.catalogue_service.mapper.BaseMapper;
import com.library.catalogue_service.model.Author;
import com.library.catalogue_service.repository.AuthorRepository;
import com.library.catalogue_service.repository.BaseRepository;
import com.library.catalogue_service.service.BaseServiceImpl;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthorServiceImpl
        extends BaseServiceImpl<Author, AuthorResponse, AuthorRequest, Long>
        implements AuthorService {

    public AuthorServiceImpl(AuthorRepository repo, AuthorMapper mapper) {
        super(repo, mapper);
    }
}