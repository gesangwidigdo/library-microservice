package com.library.book_service.feign;

import com.library.book_service.dto.author.AuthorResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "author-service")
public interface AuthorClient {
    @GetMapping("/{id}")
    AuthorResponse getById(@PathVariable Long id);
}
