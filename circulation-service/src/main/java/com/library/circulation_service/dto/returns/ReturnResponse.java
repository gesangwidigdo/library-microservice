package com.library.circulation_service.dto.returns;

import java.time.LocalDateTime;

public record ReturnResponse(
        Long id,
        Long memberId,
        Long copyId,
        LocalDateTime borrowedAt,
        LocalDateTime dueAt,
        LocalDateTime returnedAt
) {
}
