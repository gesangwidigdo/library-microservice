package com.library.circulation_service.service;

import com.library.circulation_service.client.CatalogueClient;
import com.library.circulation_service.client.MemberClient;
import com.library.circulation_service.dto.Loan.LoanRequest;
import com.library.circulation_service.dto.Loan.LoanResponse;
import com.library.circulation_service.dto.returns.ReturnResponse;
import com.library.circulation_service.mapper.LoanMapper;
import com.library.circulation_service.model.Loan;
import com.library.circulation_service.repository.LoanRepository;
import feign.FeignException;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {
    private final LoanRepository repo;
    private final LoanMapper mapper;
    private final MemberClient memberClient;
    private final CatalogueClient catalogueClient;

    @Override
    public List<LoanResponse> getAll() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public LoanResponse getById(Long id) {
        return repo.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("loan data not found"));
    }

    @Override
    public LoanResponse create(LoanRequest request) {
        try {
            memberClient.getMember(request.memberId());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "member not found");
        }

        try {
            catalogueClient.getCopy(request.copyId());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "copy not found");
        }

        // check availability of copy by checking if there's data with copy id and returned at is null
        if (repo.existsByCopyIdAndReturnedAtIsNull(request.copyId())) {
            throw new NotFoundException("copy is not available");
        }

        // continue
        Loan loan = mapper.toEntity(request);
        loan.setAvailable(false);
        loan.setBorrowedAt(LocalDateTime.now());
        loan.setDueAt(LocalDateTime.now().plusDays(14));

        Loan saved = repo.save(loan);
        return mapper.toDto(saved);
    }

    @Override
    public ReturnResponse returnBook(Long id) {
        Loan loan = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "loan data not found"));

        if (loan.getReturnedAt() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "loan already returned");
        }

        loan.setReturnedAt(LocalDateTime.now());
        return mapper.toReturnResponse(repo.save(loan));
    }

}
