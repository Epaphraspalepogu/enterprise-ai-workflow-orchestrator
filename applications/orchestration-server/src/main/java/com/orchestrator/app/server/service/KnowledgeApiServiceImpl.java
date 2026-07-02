package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.KnowledgeApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class KnowledgeApiServiceImpl implements KnowledgeApiService {

    private final DemoDataStore store;

    public KnowledgeApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public List<ApiResourceDto> search(String query) {
        return store.knowledge();
    }

    @Override
    public ApiResourceDto memoryOperation(ExecutionRequestDto request) {
        return new ApiResourceDto(
                "memory-" + request.resourceId(),
                "Memory Operation",
                "COMPLETED",
                "1.0.0",
                Instant.now(),
                Map.of("result", "Memory operation completed", "resourceId", request.resourceId())
        );
    }
}
