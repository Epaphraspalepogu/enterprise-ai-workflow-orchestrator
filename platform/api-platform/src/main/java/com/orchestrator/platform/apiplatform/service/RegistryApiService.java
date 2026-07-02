package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;

import java.util.List;

public interface RegistryApiService {
    List<ApiResourceDto> search(String query);
}