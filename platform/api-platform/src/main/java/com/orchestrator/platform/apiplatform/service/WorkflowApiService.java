package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.dto.ExecutionRequestDto;
import com.orchestrator.platform.apiplatform.dto.ValidationResultDto;
import com.orchestrator.platform.apiplatform.dto.VersionInfoDto;

import java.util.List;

public interface WorkflowApiService {
    ApiResourceDto create(ApiResourceDto request);

    ApiResourceDto update(String workflowId, ApiResourceDto request);

    void delete(String workflowId);

    ApiResourceDto get(String workflowId);

    List<ApiResourceDto> list();

    ValidationResultDto validate(String workflowId);

    ApiResourceDto execute(ExecutionRequestDto request);

    List<VersionInfoDto> versions(String workflowId);

    List<ApiResourceDto> templates();
}