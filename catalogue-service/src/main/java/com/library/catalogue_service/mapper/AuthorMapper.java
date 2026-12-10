package com.library.catalogue_service.mapper;

import com.library.catalogue_service.dto.author.AuthorRequest;
import com.library.catalogue_service.dto.author.AuthorResponse;
import com.library.catalogue_service.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthorMapper extends BaseMapper<Author, AuthorResponse, AuthorRequest> {
}