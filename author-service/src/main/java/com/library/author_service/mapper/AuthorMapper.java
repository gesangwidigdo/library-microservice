package com.library.author_service.mapper;

import com.library.author_service.dto.AuthorRequest;
import com.library.author_service.dto.AuthorResponse;
import com.library.author_service.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorResponse toDto(Author author);

    @Mapping(target = "id", ignore = true)
    Author toEntity(AuthorRequest authorRequest);
}
