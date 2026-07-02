package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.MonitoringApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/monitoring")
public class MonitoringController {

    private final MonitoringApiService monitoringApiService;

    public MonitoringController(MonitoringApiService monitoringApiService) {
        this.monitoringApiService = monitoringApiService;
    }

    @GetMapping("/health")
    public StandardResponse<ApiResourceDto> health() {
        return new StandardResponse<>(monitoringApiService.health());
    }

    @GetMapping("/readiness")
    public StandardResponse<ApiResourceDto> readiness() {
        return new StandardResponse<>(monitoringApiService.readiness());
    }

    @GetMapping("/liveness")
    public StandardResponse<ApiResourceDto> liveness() {
        return new StandardResponse<>(monitoringApiService.liveness());
    }

    @GetMapping("/metrics")
    public PaginationResponse<ApiResourceDto> metrics() {
        List<ApiResourceDto> metrics = monitoringApiService.metrics();
        return new PaginationResponse<>(metrics, metrics.size(), metrics.size(), null);
    }

    @GetMapping("/tracing")
    public PaginationResponse<ApiResourceDto> tracing() {
        List<ApiResourceDto> tracing = monitoringApiService.tracing();
        return new PaginationResponse<>(tracing, tracing.size(), tracing.size(), null);
    }
}