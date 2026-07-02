package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.AgentApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class AgentApiServiceImpl implements AgentApiService {

    private final DemoDataStore store;

    public AgentApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public ApiResourceDto create(ApiResourceDto request) {
        return request;
    }

    @Override
    public ApiResourceDto update(String agentId, ApiResourceDto request) {
        return request;
    }

    @Override
    public void delete(String agentId) {
        // Demo mode keeps seed data immutable.
    }

    @Override
    public List<ApiResourceDto> discover(String capability) {
        return store.agents();
    }

    @Override
    public ApiResourceDto execute(ExecutionRequestDto request) {
        return new ApiResourceDto(
                "agent-exec-" + request.resourceId(),
                "Agent Execution",
                "COMPLETED",
                "1.0.0",
                Instant.now(),
                Map.of("result", "Agent execution completed", "resourceId", request.resourceId())
        );
    }
}
