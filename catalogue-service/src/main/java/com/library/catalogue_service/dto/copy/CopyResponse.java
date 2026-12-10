package com.library.catalogue_service.dto.copy;

import com.library.catalogue_service.model.CopyStatus;

public record CopyResponse(Long id, Long bookId, String bookTitle, CopyStatus status) {
}
