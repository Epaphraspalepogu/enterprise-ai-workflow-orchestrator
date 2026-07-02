package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.SchedulerApiService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchedulerApiServiceImpl implements SchedulerApiService {

    private final DemoDataStore store;

    public SchedulerApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public ApiResourceDto create(ApiResourceDto request) {
        return request;
    }

    @Override
    public ApiResourceDto update(String scheduleId, ApiResourceDto request) {
        return request;
    }

    @Override
    public void delete(String scheduleId) {
        // Demo mode keeps schedules immutable.
    }

    @Override
    public List<ApiResourceDto> list() {
        return store.schedules();
    }
}
