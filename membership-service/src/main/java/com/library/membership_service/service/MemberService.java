package com.library.membership_service.service;

import com.library.membership_service.dto.MemberRequest;
import com.library.membership_service.dto.MemberResponse;

import java.util.List;

public interface MemberService {
    List<MemberResponse> getAll();
    MemberResponse getById(Long id);
    MemberResponse create(MemberRequest request);
    MemberResponse update(Long id, MemberRequest request);
    void delete(Long id);
}
