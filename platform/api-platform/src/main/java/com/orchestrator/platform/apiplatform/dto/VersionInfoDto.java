package com.orchestrator.platform.apiplatform.dto;

import java.time.Instant;

public record VersionInfoDto(String resourceId, String version, String status, Instant createdAt, String createdBy) {
}