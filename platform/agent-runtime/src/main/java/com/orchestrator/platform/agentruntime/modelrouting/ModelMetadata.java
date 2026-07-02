package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.Map;

public record ModelMetadata(
        String modelId,
        String provider,
        String region,
        String qualityProfile,
        Map<String, String> tags
) {
}