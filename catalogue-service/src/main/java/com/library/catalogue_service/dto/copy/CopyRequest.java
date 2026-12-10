package com.library.catalogue_service.dto.copy;

import com.library.catalogue_service.model.CopyStatus;

public record CopyRequest(Long bookId, CopyStatus status) {
}
