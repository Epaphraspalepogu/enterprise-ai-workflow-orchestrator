package com.orchestrator.platform.apiplatform.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;

import java.util.List;

public interface SchedulerApiService {
    ApiResourceDto create(ApiResourceDto request);

    ApiResourceDto update(String scheduleId, ApiResourceDto request);

    void delete(String scheduleId);

    List<ApiResourceDto> list();
}