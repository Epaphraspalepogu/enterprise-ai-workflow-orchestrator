package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.Map;

public record ModelRequest(
        String prompt,
        ModelConfiguration configuration,
        Map<String, Object> context,
        String requestedModelId
) {
}