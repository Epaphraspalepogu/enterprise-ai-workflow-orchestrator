package com.orchestrator.platform.apiplatform.dto;

import java.time.Instant;
import java.util.Map;

public record ApiResourceDto(String id, String name, String status, String version, Instant updatedAt, Map<String, Object> attributes) {
    public ApiResourceDto {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}