package com.library.membership_service.mapper;

import com.library.membership_service.dto.MemberRequest;
import com.library.membership_service.dto.MemberResponse;
import com.library.membership_service.model.Member;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface MemberMapper {
    MemberResponse toDto(Member entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    Member toEntity(MemberRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    void updateEntity(MemberRequest request, @MappingTarget Member entity);
}
