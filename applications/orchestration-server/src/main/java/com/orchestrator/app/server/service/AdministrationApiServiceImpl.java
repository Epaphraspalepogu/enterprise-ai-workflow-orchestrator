package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.AdministrationApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class AdministrationApiServiceImpl implements AdministrationApiService {

    private final DemoDataStore store;

    public AdministrationApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public ApiResourceDto platformStatus() {
        return new ApiResourceDto(
                "platform-summary",
                "Platform Summary",
                "HEALTHY",
                "1.0.0",
                Instant.now(),
                Map.of(
                        "runningExecutions", store.executions().size(),
                        "workflowCount", store.workflows().size(),
                        "failureRate", 0.01,
                        "tokenUsage", 245000,
                        "estimatedCost", 12.50
                )
        );
    }

    @Override
    public List<ApiResourceDto> users() {
        return List.of(new ApiResourceDto("user-demo", "demo.user", "ACTIVE", "1.0.0", Instant.now(), Map.of()));
    }

    @Override
    public List<ApiResourceDto> organizations() {
        return List.of(new ApiResourceDto("org-demo", "Demo Organization", "ACTIVE", "1.0.0", Instant.now(), Map.of()));
    }

    @Override
    public List<ApiResourceDto> workspaces() {
        return List.of(new ApiResourceDto("ws-demo", "Demo Workspace", "ACTIVE", "1.0.0", Instant.now(), Map.of()));
    }

    @Override
    public List<ApiResourceDto> projects() {
        return List.of(new ApiResourceDto("proj-demo", "RC1 Demo Project", "ACTIVE", "1.0.0", Instant.now(), Map.of()));
    }
}
