package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;
import com.orchestrator.platform.apiplatform.service.WorkflowApiService;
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
@RequestMapping("/api/v1/workflows")
public class WorkflowController {

    private final WorkflowApiService workflowApiService;

    public WorkflowController(WorkflowApiService workflowApiService) {
        this.workflowApiService = workflowApiService;
    }

    @PostMapping
    public StandardResponse<ApiResourceDto> create(@Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(workflowApiService.create(request));
    }

    @PutMapping("/{workflowId}")
    public StandardResponse<ApiResourceDto> update(@PathVariable String workflowId, @Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(workflowApiService.update(workflowId, request));
    }

    @DeleteMapping("/{workflowId}")
    public void delete(@PathVariable String workflowId) {
        workflowApiService.delete(workflowId);
    }

    @GetMapping("/{workflowId}")
    public StandardResponse<ApiResourceDto> get(@PathVariable String workflowId) {
        return new StandardResponse<>(workflowApiService.get(workflowId));
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> list() {
        List<ApiResourceDto> workflows = workflowApiService.list();
        return new PaginationResponse<>(workflows, workflows.size(), workflows.size(), null);
    }

    @GetMapping("/{workflowId}/validate")
    public StandardResponse<ValidationResultDto> validate(@PathVariable String workflowId) {
        return new StandardResponse<>(workflowApiService.validate(workflowId));
    }

    @PostMapping("/execute")
    public StandardResponse<ApiResourceDto> execute(@Valid @RequestBody ExecutionRequestDto request) {
        return new StandardResponse<>(workflowApiService.execute(request));
    }

    @GetMapping("/{workflowId}/versions")
    public PaginationResponse<VersionInfoDto> versions(@PathVariable String workflowId) {
        List<VersionInfoDto> versions = workflowApiService.versions(workflowId);
        return new PaginationResponse<>(versions, versions.size(), versions.size(), null);
    }

    @GetMapping("/templates")
    public PaginationResponse<ApiResourceDto> templates() {
        List<ApiResourceDto> templates = workflowApiService.templates();
        return new PaginationResponse<>(templates, templates.size(), templates.size(), null);
    }
}