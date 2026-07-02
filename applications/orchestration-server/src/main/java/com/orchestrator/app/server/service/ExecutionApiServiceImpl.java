package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.service.ExecutionApiService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExecutionApiServiceImpl implements ExecutionApiService {

    private final DemoDataStore store;

    public ExecutionApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public List<ApiResourceDto> list() {
        return store.executions();
    }

    @Override
    public ApiResourceDto status(String executionId) {
        ApiResourceDto execution = store.execution(executionId);
        if (execution == null) {
            throw new IllegalArgumentException("Unknown execution: " + executionId);
        }
        return execution;
    }

    @Override
    public List<ApiResourceDto> history(String executionId) {
        return store.history(executionId);
    }

    @Override
    public ApiResourceDto start(ExecutionRequestDto request) {
        return store.executeWorkflow(request.resourceId(), request.inputs());
    }

    @Override
    public void cancel(String executionId) {
        // Demo mode leaves execution history immutable.
    }
}
