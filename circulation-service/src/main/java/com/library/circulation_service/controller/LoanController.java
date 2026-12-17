package com.library.circulation_service.controller;

import com.library.circulation_service.dto.Loan.LoanRequest;
import com.library.circulation_service.dto.Loan.LoanResponse;
import com.library.circulation_service.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/loan")
public class LoanController {
    private final LoanService svc;

    @GetMapping
    public ResponseEntity<List<LoanResponse>> getAll() {
        List<LoanResponse> data = svc.getAll();
        return ResponseEntity.ok(data);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponse> getById(@PathVariable Long id) {
        LoanResponse data = svc.getById(id);
        return ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<LoanResponse> create(@RequestBody LoanRequest request) {
        LoanResponse saved = svc.create(request);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
}
