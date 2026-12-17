package com.library.circulation_service.client;

import com.library.circulation_service.dto.copy.CopyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "catalogue-service")
public interface CatalogueClient {
    @GetMapping("/copy/{id}")
    CopyResponse getCopy(@PathVariable Long id);
}
