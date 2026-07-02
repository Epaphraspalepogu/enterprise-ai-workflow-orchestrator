package com.orchestrator.platform.registry.versioning;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.util.Map;

public record VersionDiff(Version fromVersion, Version toVersion, Map<String, String> changedFields) {
}