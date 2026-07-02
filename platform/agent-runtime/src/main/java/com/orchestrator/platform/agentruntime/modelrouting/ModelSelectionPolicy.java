package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.List;

public interface ModelSelectionPolicy {
    ModelProvider select(ModelRequest request, List<ModelProvider> candidates);
}