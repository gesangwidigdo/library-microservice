package com.bookstore.book_service.dto;

public record BookRequest(String isbn, String title, String description, String author) {
}
