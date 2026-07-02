package com.orchestrator.platform.agentruntime.domain.model;

import java.util.Set;

public record AgentCapabilities(
        Set<String> tools,
        Set<String> memoryModes,
        Set<String> responseFormats,
        boolean supportsStreaming
) {
}