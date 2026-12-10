package com.library.member_service.service;

import com.library.member_service.dto.MemberRequest;
import com.library.member_service.dto.MemberResponse;

import java.util.List;

public interface MemberService {
    List<MemberResponse> getAll();
    MemberResponse getById(Long id);
    MemberResponse create(MemberRequest memberRequest);
    MemberResponse update(Long id, MemberRequest memberRequest);
    void delete(Long id);
}
