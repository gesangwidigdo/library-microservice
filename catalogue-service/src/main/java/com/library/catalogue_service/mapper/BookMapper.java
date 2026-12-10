package com.library.catalogue_service.mapper;

import com.library.catalogue_service.dto.author.AuthorSummary;
import com.library.catalogue_service.dto.book.BookRequest;
import com.library.catalogue_service.dto.book.BookResponse;
import com.library.catalogue_service.model.Author;
import com.library.catalogue_service.model.Book;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface BookMapper extends BaseMapper<Book, BookResponse, BookRequest> {
    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "authors", ignore = true)
    Book toEntity(BookRequest request);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "authors", ignore = true)
    void updateEntity(BookRequest request, @MappingTarget Book entity);

    AuthorSummary toAuthorSummary(Author author);
}
