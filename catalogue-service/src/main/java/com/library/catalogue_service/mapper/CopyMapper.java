package com.library.catalogue_service.mapper;

import com.library.catalogue_service.dto.copy.CopyRequest;
import com.library.catalogue_service.dto.copy.CopyResponse;
import com.library.catalogue_service.model.Copy;
import com.library.catalogue_service.model.CopyStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CopyMapper extends BaseMapper<Copy, CopyResponse, CopyRequest> {
    @Override
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    CopyResponse toDto(Copy entity);

    @Override
    @Mapping(target = "book", ignore = true)
    @Mapping(target = "status", defaultValue = "AVAILABLE")
    Copy toEntity(CopyRequest request);

    @Override
    @Mapping(target = "book", ignore = true)
    void updateEntity(CopyRequest request, @MappingTarget Copy entity);
}
