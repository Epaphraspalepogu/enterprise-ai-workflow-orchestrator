package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.List;

public final class FirstMatchSelectionPolicy implements ModelSelectionPolicy {
    @Override
    public ModelProvider select(ModelRequest request, List<ModelProvider> candidates) {
        return candidates.stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("no model provider available for request"));
    }
}