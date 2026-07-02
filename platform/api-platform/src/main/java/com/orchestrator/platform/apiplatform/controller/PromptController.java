package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;
import com.orchestrator.platform.apiplatform.service.PromptApiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prompts")
public class PromptController {

    private final PromptApiService promptApiService;

    public PromptController(PromptApiService promptApiService) {
        this.promptApiService = promptApiService;
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> list() {
        List<ApiResourceDto> prompts = promptApiService.list();
        return new PaginationResponse<>(prompts, prompts.size(), prompts.size(), null);
    }

    @PostMapping
    public StandardResponse<ApiResourceDto> create(@Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(promptApiService.create(request));
    }

    @PutMapping("/{promptId}")
    public StandardResponse<ApiResourceDto> update(@PathVariable String promptId, @Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(promptApiService.update(promptId, request));
    }

    @DeleteMapping("/{promptId}")
    public void delete(@PathVariable String promptId) {
        promptApiService.delete(promptId);
    }

    @PostMapping("/render")
    public StandardResponse<ApiResourceDto> render(@Valid @RequestBody ExecutionRequestDto request) {
        return new StandardResponse<>(promptApiService.render(request));
    }

    @GetMapping("/{promptId}/evaluate")
    public StandardResponse<ValidationResultDto> evaluate(@PathVariable String promptId) {
        return new StandardResponse<>(promptApiService.evaluate(promptId));
    }

    @GetMapping("/{promptId}/versions")
    public PaginationResponse<VersionInfoDto> versions(@PathVariable String promptId) {
        List<VersionInfoDto> versions = promptApiService.versions(promptId);
        return new PaginationResponse<>(versions, versions.size(), versions.size(), null);
    }
}