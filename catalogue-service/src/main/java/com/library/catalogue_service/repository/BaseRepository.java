package com.library.catalogue_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;

@NoRepositoryBean
public interface BaseRepository<E, ID> extends JpaRepository<E, ID> {
    List<E> findByDeletedAtIsNull();
    Optional<E> findByIdAndDeletedAtIsNull(ID id);
}
