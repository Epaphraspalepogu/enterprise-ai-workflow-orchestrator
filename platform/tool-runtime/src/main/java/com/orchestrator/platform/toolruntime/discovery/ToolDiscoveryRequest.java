package com.orchestrator.platform.toolruntime.discovery;

import java.util.Set;

public record ToolDiscoveryRequest(Set<String> tags, Set<String> categories, String providerType) {
}