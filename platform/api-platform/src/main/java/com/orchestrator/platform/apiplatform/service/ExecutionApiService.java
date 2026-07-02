package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;

import java.util.List;

public interface ExecutionApiService {
    List<ApiResourceDto> list();

    ApiResourceDto status(String executionId);

    List<ApiResourceDto> history(String executionId);

    ApiResourceDto start(ExecutionRequestDto request);

    void cancel(String executionId);
}