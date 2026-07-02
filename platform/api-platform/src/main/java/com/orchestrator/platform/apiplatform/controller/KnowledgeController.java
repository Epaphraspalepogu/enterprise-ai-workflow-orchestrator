package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.KnowledgeApiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/knowledge")
public class KnowledgeController {

    private final KnowledgeApiService knowledgeApiService;

    public KnowledgeController(KnowledgeApiService knowledgeApiService) {
        this.knowledgeApiService = knowledgeApiService;
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> search(@RequestParam(defaultValue = "*") String query) {
        List<ApiResourceDto> results = knowledgeApiService.search(query);
        return new PaginationResponse<>(results, results.size(), results.size(), null);
    }

    @PostMapping("/memory")
    public StandardResponse<ApiResourceDto> memory(@Valid @RequestBody ExecutionRequestDto request) {
        return new StandardResponse<>(knowledgeApiService.memoryOperation(request));
    }
}