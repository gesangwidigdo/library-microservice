package com.bookstore.book_service.mapper;

import com.bookstore.book_service.dto.BookRequest;
import com.bookstore.book_service.dto.BookResponse;
import com.bookstore.book_service.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookResponse toDto(Book book);

    @Mapping(target = "id", ignore = true)
    Book toEntity(BookRequest bookRequest);
}
