package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.AgentApiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/agents")
public class AgentController {

    private final AgentApiService agentApiService;

    public AgentController(AgentApiService agentApiService) {
        this.agentApiService = agentApiService;
    }

    @PostMapping
    public StandardResponse<ApiResourceDto> create(@Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(agentApiService.create(request));
    }

    @PutMapping("/{agentId}")
    public StandardResponse<ApiResourceDto> update(@PathVariable String agentId, @Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(agentApiService.update(agentId, request));
    }

    @DeleteMapping("/{agentId}")
    public void delete(@PathVariable String agentId) {
        agentApiService.delete(agentId);
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> discover(@RequestParam(defaultValue = "*") String capability) {
        List<ApiResourceDto> agents = agentApiService.discover(capability);
        return new PaginationResponse<>(agents, agents.size(), agents.size(), null);
    }

    @PostMapping("/execute")
    public StandardResponse<ApiResourceDto> execute(@Valid @RequestBody ExecutionRequestDto request) {
        return new StandardResponse<>(agentApiService.execute(request));
    }
}