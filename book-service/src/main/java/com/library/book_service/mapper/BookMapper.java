package com.library.book_service.mapper;

import com.library.book_service.dto.BookRequest;
import com.library.book_service.dto.BookResponse;
import com.library.book_service.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookResponse toDto(Book book);

    @Mapping(target = "id", ignore = true)
    Book toEntity(BookRequest bookRequest);
}
