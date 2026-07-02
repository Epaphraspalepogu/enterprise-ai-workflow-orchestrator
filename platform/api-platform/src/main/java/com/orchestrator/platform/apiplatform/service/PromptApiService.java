package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;

import java.util.List;

public interface PromptApiService {
    List<ApiResourceDto> list();

    ApiResourceDto create(ApiResourceDto request);

    ApiResourceDto update(String promptId, ApiResourceDto request);

    void delete(String promptId);

    ApiResourceDto render(ExecutionRequestDto request);

    ValidationResultDto evaluate(String promptId);

    List<VersionInfoDto> versions(String promptId);
}