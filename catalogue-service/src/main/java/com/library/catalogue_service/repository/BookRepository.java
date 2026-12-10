package com.library.catalogue_service.repository;

import com.library.catalogue_service.model.Book;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends BaseRepository<Book, Long> {
    @Override
    @EntityGraph(attributePaths = "authors")
    List<Book> findByDeletedAtIsNull();

    @Override
    @EntityGraph(attributePaths = "authors")
    Optional<Book> findByIdAndDeletedAtIsNull(Long id);
}
