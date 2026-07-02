package com.orchestrator.platform.apiplatform.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Map;

public record ExecutionRequestDto(@NotBlank String resourceId, Map<String, Object> inputs) {
    public ExecutionRequestDto {
        inputs = inputs == null ? Map.of() : Map.copyOf(inputs);
    }
}