package com.library.circulation_service.dto.copy;

import com.library.circulation_service.model.CopyStatus;

public record CopyResponse(Long id, Long bookId, String bookTitle, CopyStatus status) {
}
