package com.orchestrator.platform.toolruntime.providers;

import java.util.Map;

public record ProviderMetadata(String providerId, String type, String version, Map<String, String> labels) {
}