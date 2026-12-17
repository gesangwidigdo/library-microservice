package com.library.circulation_service.client;

import com.library.circulation_service.dto.member.MemberResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "membership-service")
public interface MemberClient {
    @GetMapping("member/{id}")
    MemberResponse getMember(@PathVariable Long id);
}
