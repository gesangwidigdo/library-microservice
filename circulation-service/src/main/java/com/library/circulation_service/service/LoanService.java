package com.library.circulation_service.service;

import com.library.circulation_service.dto.Loan.LoanRequest;
import com.library.circulation_service.dto.Loan.LoanResponse;
import com.library.circulation_service.dto.returns.ReturnResponse;

import java.util.List;

public interface LoanService {
    List<LoanResponse> getAll();
    LoanResponse getById(Long id);
    LoanResponse create(LoanRequest request);
    ReturnResponse returnBook(Long id);
}
