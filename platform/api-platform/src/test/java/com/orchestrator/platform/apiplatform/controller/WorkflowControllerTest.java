package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;
import com.orchestrator.platform.apiplatform.service.WorkflowApiService;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class WorkflowControllerTest {

    @Test
    void shouldDelegateWorkflowOperations() {
        WorkflowApiService service = new WorkflowApiService() {
            @Override
            public ApiResourceDto create(ApiResourceDto request) {
                return request;
            }

            @Override
            public ApiResourceDto update(String workflowId, ApiResourceDto request) {
                return new ApiResourceDto(workflowId, request.name(), "UPDATED", request.version(), request.updatedAt(), request.attributes());
            }

            @Override
            public void delete(String workflowId) {
            }

            @Override
            public ApiResourceDto get(String workflowId) {
                return resource(workflowId);
            }

            @Override
            public List<ApiResourceDto> list() {
                return List.of(resource("wf-1"), resource("wf-2"));
            }

            @Override
            public ValidationResultDto validate(String workflowId) {
                return new ValidationResultDto(true, List.of(), List.of("non-blocking"));
            }

            @Override
            public ApiResourceDto execute(ExecutionRequestDto request) {
                return resource(request.resourceId());
            }

            @Override
            public List<VersionInfoDto> versions(String workflowId) {
                return List.of(new VersionInfoDto(workflowId, "v1", "PUBLISHED", Instant.parse("2026-01-01T00:00:00Z"), "system"));
            }

            @Override
            public List<ApiResourceDto> templates() {
                return List.of(resource("tpl-1"));
            }
        };

        WorkflowController controller = new WorkflowController(service);
        StandardResponse<ApiResourceDto> created = controller.create(resource("wf-1"));
        PaginationResponse<ApiResourceDto> listed = controller.list();
        StandardResponse<ValidationResultDto> validated = controller.validate("wf-1");
        PaginationResponse<VersionInfoDto> versions = controller.versions("wf-1");

        assertEquals("wf-1", created.data().id());
        assertEquals(2, listed.items().size());
        assertEquals(true, validated.data().valid());
        assertEquals(1, versions.items().size());
        assertNotNull(controller.execute(new ExecutionRequestDto("wf-1", Map.of("input", "value"))).data());
    }

    private static ApiResourceDto resource(String id) {
        return new ApiResourceDto(id, "workflow", "ACTIVE", "v1", Instant.parse("2026-01-01T00:00:00Z"), Map.of("k", "v"));
    }
}