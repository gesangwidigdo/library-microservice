package com.library.member_service.dto;

import com.library.member_service.model.Gender;

public record MemberRequest(String name, String address, Gender gender) {
}
