package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.Set;

public record ModelCapabilities(
        Set<String> modalities,
        Set<String> safetyFeatures,
        boolean supportsFunctionCalling,
        boolean supportsStructuredOutput
) {
}