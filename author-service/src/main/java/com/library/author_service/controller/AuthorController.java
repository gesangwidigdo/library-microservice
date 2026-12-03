package com.library.author_service.controller;

import com.library.author_service.dto.AuthorRequest;
import com.library.author_service.dto.AuthorResponse;
import com.library.author_service.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService svc;

    @GetMapping
    public ResponseEntity<List<AuthorResponse>> getAll() {
        List<AuthorResponse> authors = svc.getAll();
        return ResponseEntity.ok(authors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getById(@PathVariable Long id) {
        AuthorResponse author = svc.getById(id);
        return ResponseEntity.ok(author);
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@RequestBody AuthorRequest authorRequest) {
        AuthorResponse saved = svc.create(authorRequest);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> update(@PathVariable Long id, @RequestBody AuthorRequest authorRequest) {
        AuthorResponse updated = svc.update(id, authorRequest);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.ok("author deleted successfully");
    }
}
