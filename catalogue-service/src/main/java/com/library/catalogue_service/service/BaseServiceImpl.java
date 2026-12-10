package com.library.catalogue_service.service;

import com.library.catalogue_service.mapper.BaseMapper;
import com.library.catalogue_service.model.BaseModel;
import com.library.catalogue_service.repository.BaseRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
public abstract class BaseServiceImpl<E extends BaseModel, T, R, ID> implements BaseService<T, R, ID> {
    private final BaseRepository<E, ID> repo;
    private final BaseMapper<E, T, R> mapper;

    @Override
    @Transactional(readOnly = true)
    public List<T> getAll() {
        return repo.findByDeletedAtIsNull().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public T getById(ID id) {
        return repo.findByIdAndDeletedAtIsNull(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("resource not found"));
    }

    @Override
    @Transactional
    public T create(R request) {
        E entity = mapper.toEntity(request);
        beforeCreate(entity, request);
        entity.setCreatedAt(LocalDateTime.now());
        E saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public T update(ID id, R request) {
        E entity = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("resource not found"));

        mapper.updateEntity(request, entity);
        beforeUpdate(entity, request);
        entity.setUpdatedAt(LocalDateTime.now());
        E saved = repo.save(entity);

        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public void delete(ID id) {
        E entity = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("resource not found"));

        entity.setDeletedAt(LocalDateTime.now());
        repo.save(entity);
    }

    protected void beforeCreate(E entity, R request) {}
    protected void beforeUpdate(E entity, R request) {}
}
