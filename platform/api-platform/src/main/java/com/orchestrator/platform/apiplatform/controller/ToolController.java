package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.ToolApiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tools")
public class ToolController {

    private final ToolApiService toolApiService;

    public ToolController(ToolApiService toolApiService) {
        this.toolApiService = toolApiService;
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> discover(@RequestParam(defaultValue = "*") String capability) {
        List<ApiResourceDto> tools = toolApiService.discover(capability);
        return new PaginationResponse<>(tools, tools.size(), tools.size(), null);
    }

    @PostMapping("/execute")
    public StandardResponse<ApiResourceDto> execute(@Valid @RequestBody ExecutionRequestDto request) {
        return new StandardResponse<>(toolApiService.execute(request));
    }
}