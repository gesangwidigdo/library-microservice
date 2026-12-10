package com.library.catalogue_service.dto.book;

import com.library.catalogue_service.dto.author.AuthorSummary;

import java.util.Set;

public record BookResponse(
        Long id,
        String isbn,
        String title,
        String description,
        Set<AuthorSummary> authors
) {
}
