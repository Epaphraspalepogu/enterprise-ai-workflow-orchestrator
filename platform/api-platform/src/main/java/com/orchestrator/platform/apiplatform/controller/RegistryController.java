package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.RegistryApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registry")
public class RegistryController {

    private final RegistryApiService registryApiService;

    public RegistryController(RegistryApiService registryApiService) {
        this.registryApiService = registryApiService;
    }

    @GetMapping("/search")
    public PaginationResponse<ApiResourceDto> search(@RequestParam String query) {
        List<ApiResourceDto> results = registryApiService.search(query);
        return new PaginationResponse<>(results, results.size(), results.size(), null);
    }
}