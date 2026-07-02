package com.orchestrator.platform.toolruntime.providers;

import java.util.Map;

public record ProviderConfiguration(String providerType, Map<String, Object> options) {
}