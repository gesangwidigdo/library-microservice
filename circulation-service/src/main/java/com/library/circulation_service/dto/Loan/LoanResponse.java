package com.library.circulation_service.dto.Loan;

import java.time.LocalDateTime;

public record LoanResponse(Long id, Long memberId, Long copyId, LocalDateTime borrowedAt, LocalDateTime dueAt) {
}
