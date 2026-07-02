package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.SchedulerApiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/scheduler")
public class SchedulerController {

    private final SchedulerApiService schedulerApiService;

    public SchedulerController(SchedulerApiService schedulerApiService) {
        this.schedulerApiService = schedulerApiService;
    }

    @PostMapping
    public StandardResponse<ApiResourceDto> create(@Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(schedulerApiService.create(request));
    }

    @PutMapping("/{scheduleId}")
    public StandardResponse<ApiResourceDto> update(@PathVariable String scheduleId, @Valid @RequestBody ApiResourceDto request) {
        return new StandardResponse<>(schedulerApiService.update(scheduleId, request));
    }

    @DeleteMapping("/{scheduleId}")
    public void delete(@PathVariable String scheduleId) {
        schedulerApiService.delete(scheduleId);
    }

    @GetMapping
    public PaginationResponse<ApiResourceDto> list() {
        List<ApiResourceDto> schedules = schedulerApiService.list();
        return new PaginationResponse<>(schedules, schedules.size(), schedules.size(), null);
    }
}