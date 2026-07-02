package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;

import java.util.List;

public interface MonitoringApiService {
    ApiResourceDto health();

    ApiResourceDto readiness();

    ApiResourceDto liveness();

    List<ApiResourceDto> metrics();

    List<ApiResourceDto> tracing();
}