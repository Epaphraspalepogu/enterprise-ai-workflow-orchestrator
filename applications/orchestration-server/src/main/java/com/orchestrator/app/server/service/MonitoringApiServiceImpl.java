package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.MonitoringApiService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class MonitoringApiServiceImpl implements MonitoringApiService {

    private final DemoDataStore store;

    public MonitoringApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public ApiResourceDto health() {
        return status("health", "UP");
    }

    @Override
    public ApiResourceDto readiness() {
        return status("readiness", "READY");
    }

    @Override
    public ApiResourceDto liveness() {
        return status("liveness", "ALIVE");
    }

    @Override
    public List<ApiResourceDto> metrics() {
        Instant now = Instant.now();
        return List.of(
                metric("runningExecutions", store.executions().size(), now),
                metric("workflowCount", store.workflows().size(), now),
                metric("failureRate", 0.01, now),
                metric("estimatedCost", 12.50, now)
        );
    }

    @Override
    public List<ApiResourceDto> tracing() {
        return List.of(new ApiResourceDto(
                "trace-rc1",
                "workflow.execution.trace",
                "OK",
                "1.0.0",
                Instant.now(),
                Map.of("traceId", "trace-rc1", "spanCount", 12)
        ));
    }

    private static ApiResourceDto status(String id, String value) {
        return new ApiResourceDto(id, id, value, "1.0.0", Instant.now(), Map.of("status", value));
    }

    private static ApiResourceDto metric(String name, Number value, Instant timestamp) {
        return new ApiResourceDto(
                "metric-" + name,
                name,
                "OK",
                "1.0.0",
                timestamp,
                Map.of("name", name, "value", value, "timestamp", timestamp.toString())
        );
    }
}
