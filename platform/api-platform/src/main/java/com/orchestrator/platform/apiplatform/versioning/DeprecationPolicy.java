package com.orchestrator.platform.apiplatform.versioning;

import java.time.Instant;

public record DeprecationPolicy(String version, Instant deprecatedAt, Instant sunsetAt, String migrationGuide) {
}