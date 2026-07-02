package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;

import java.util.List;

public interface ToolApiService {
    List<ApiResourceDto> discover(String capability);

    ApiResourceDto execute(ExecutionRequestDto request);
}