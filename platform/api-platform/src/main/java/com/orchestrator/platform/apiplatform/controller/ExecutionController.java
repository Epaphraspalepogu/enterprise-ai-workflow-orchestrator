package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.ExecutionApiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/executions")
public class ExecutionController {

    private final ExecutionApiService executionApiService;

    public ExecutionController(ExecutionApiService executionApiService) {
        this.executionApiService = executionApiService;
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> list() {
        List<ApiResourceDto> executions = executionApiService.list();
        return new PaginationResponse<>(executions, executions.size(), executions.size(), null);
    }

    @GetMapping("/{executionId}")
    public StandardResponse<ApiResourceDto> status(@PathVariable String executionId) {
        return new StandardResponse<>(executionApiService.status(executionId));
    }

    @GetMapping("/{executionId}/history")
    public PaginationResponse<ApiResourceDto> history(@PathVariable String executionId) {
        List<ApiResourceDto> history = executionApiService.history(executionId);
        return new PaginationResponse<>(history, history.size(), history.size(), null);
    }

    @PostMapping
    public StandardResponse<ApiResourceDto> start(@Valid @RequestBody ExecutionRequestDto request) {
        return new StandardResponse<>(executionApiService.start(request));
    }

    @DeleteMapping("/{executionId}")
    public void cancel(@PathVariable String executionId) {
        executionApiService.cancel(executionId);
    }
}