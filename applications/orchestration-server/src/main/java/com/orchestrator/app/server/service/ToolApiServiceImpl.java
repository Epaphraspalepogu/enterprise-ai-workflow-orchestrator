package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.ToolApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class ToolApiServiceImpl implements ToolApiService {

    private final DemoDataStore store;

    public ToolApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public List<ApiResourceDto> discover(String capability) {
        return store.tools();
    }

    @Override
    public ApiResourceDto execute(ExecutionRequestDto request) {
        return new ApiResourceDto(
                "tool-exec-" + request.resourceId(),
                "Tool Execution",
                "COMPLETED",
                "1.0.0",
                Instant.now(),
                Map.of("result", "Tool call completed", "resourceId", request.resourceId())
        );
    }
}
