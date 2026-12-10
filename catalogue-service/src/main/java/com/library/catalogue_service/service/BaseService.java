package com.library.catalogue_service.service;

import java.util.List;

public interface BaseService<T, R, ID> {
    List<T> getAll();
    T getById(ID id);
    T create(R request);
    T update(ID id, R request);
    void delete(ID id);
}
