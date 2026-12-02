package com.bookstore.book_service.dto;

public record BookResponse(Long id, String isbn, String title, String description, String author) {
}
