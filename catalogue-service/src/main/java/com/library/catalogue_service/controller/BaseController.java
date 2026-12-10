package com.library.catalogue_service.controller;

import com.library.catalogue_service.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
public class BaseController<T, R, ID> {
    private final BaseService<T, R, ID> svc;

    @GetMapping
    public ResponseEntity<List<T>> getAll() {
        List<T> data = svc.getAll();
        return ResponseEntity.ok(data);
    }

    @GetMapping("/{id}")
    public ResponseEntity<T> getById(@PathVariable ID id) {
        T data = svc.getById(id);
        return ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<T> create(@RequestBody R request) {
        T saved = svc.create(request);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<T> update(@PathVariable ID id, @RequestBody R request) {
        T updated = svc.update(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable ID id) {
        svc.delete(id);
        return ResponseEntity.ok("resource deleted successfully");
    }
}
