package com.library.catalogue_service.repository;

import com.library.catalogue_service.model.Author;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends BaseRepository<Author, Long> {
}
