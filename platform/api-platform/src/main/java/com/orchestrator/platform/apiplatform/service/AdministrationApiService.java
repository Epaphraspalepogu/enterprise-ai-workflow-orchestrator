package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;

import java.util.List;

public interface AdministrationApiService {
    ApiResourceDto platformStatus();

    List<ApiResourceDto> users();

    List<ApiResourceDto> organizations();

    List<ApiResourceDto> workspaces();

    List<ApiResourceDto> projects();
}