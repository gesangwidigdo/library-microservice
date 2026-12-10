package com.library.member_service.mapper;

import com.library.member_service.dto.MemberRequest;
import com.library.member_service.dto.MemberResponse;
import com.library.member_service.model.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MemberMapper {
    MemberResponse toDto(Member member);

    @Mapping(target = "id", ignore = true)
    Member toEntity(MemberRequest memberRequest);
}
