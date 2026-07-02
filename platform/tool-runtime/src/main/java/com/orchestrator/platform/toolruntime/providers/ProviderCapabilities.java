package com.orchestrator.platform.toolruntime.providers;

import java.util.Set;

public record ProviderCapabilities(Set<String> protocols, Set<String> operations, boolean supportsStreaming, boolean supportsAsync) {
}