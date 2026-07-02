package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;
import com.orchestrator.platform.apiplatform.service.WorkflowApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class WorkflowApiServiceImpl implements WorkflowApiService {

    private final DemoDataStore store;

    public WorkflowApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public ApiResourceDto create(ApiResourceDto request) {
        return request;
    }

    @Override
    public ApiResourceDto update(String workflowId, ApiResourceDto request) {
        return request;
    }

    @Override
    public void delete(String workflowId) {
        // Demo mode keeps seed data immutable.
    }

    @Override
    public ApiResourceDto get(String workflowId) {
        return store.workflows().stream()
                .filter(item -> item.id().equals(workflowId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown workflow: " + workflowId));
    }

    @Override
    public List<ApiResourceDto> list() {
        return store.workflows();
    }

    @Override
    public ValidationResultDto validate(String workflowId) {
        get(workflowId);
        return new ValidationResultDto(true, List.of(), List.of("Demo validation mode enabled"));
    }

    @Override
    public ApiResourceDto execute(ExecutionRequestDto request) {
        return store.executeWorkflow(request.resourceId(), request.inputs());
    }

    @Override
    public List<VersionInfoDto> versions(String workflowId) {
        return List.of(new VersionInfoDto(workflowId, "1.0.0", "PUBLISHED", Instant.now(), "platform-team"));
    }

    @Override
    public List<ApiResourceDto> templates() {
        return store.workflows();
    }
}
