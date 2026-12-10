package com.library.catalogue_service.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record BookRequest(
        @NotNull @NotBlank String isbn,
        String title,
        String description,
        @NotNull Set<Long> authorIds
) {
}
