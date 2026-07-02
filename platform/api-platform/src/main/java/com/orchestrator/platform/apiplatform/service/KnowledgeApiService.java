package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;

import java.util.List;

public interface KnowledgeApiService {
    List<ApiResourceDto> search(String query);

    ApiResourceDto memoryOperation(ExecutionRequestDto request);
}