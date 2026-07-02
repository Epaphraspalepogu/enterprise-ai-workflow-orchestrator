package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;
import com.orchestrator.platform.apiplatform.service.PromptApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class PromptApiServiceImpl implements PromptApiService {

    private final DemoDataStore store;

    public PromptApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public List<ApiResourceDto> list() {
        return store.prompts();
    }

    @Override
    public ApiResourceDto create(ApiResourceDto request) {
        return request;
    }

    @Override
    public ApiResourceDto update(String promptId, ApiResourceDto request) {
        return request;
    }

    @Override
    public void delete(String promptId) {
        // Demo mode keeps prompts immutable.
    }

    @Override
    public ApiResourceDto render(ExecutionRequestDto request) {
        return new ApiResourceDto(
                "render-" + request.resourceId(),
                "Rendered Prompt",
                "COMPLETED",
                "1.0.0",
                Instant.now(),
                Map.of("prompt", "Hello " + request.inputs().getOrDefault("user", "there"))
        );
    }

    @Override
    public ValidationResultDto evaluate(String promptId) {
        return new ValidationResultDto(true, List.of(), List.of("No policy issues"));
    }

    @Override
    public List<VersionInfoDto> versions(String promptId) {
        return List.of(new VersionInfoDto(promptId, "1.0.0", "PUBLISHED", Instant.now(), "platform-team"));
    }
}
