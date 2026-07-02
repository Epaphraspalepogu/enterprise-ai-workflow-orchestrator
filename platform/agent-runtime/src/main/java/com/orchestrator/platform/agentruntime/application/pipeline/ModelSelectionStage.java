package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.modelrouting.ModelRequest;
import com.orchestrator.platform.agentruntime.modelrouting.ModelSelection;

public interface ModelSelectionStage {
    ModelSelection select(ModelRequest request);
}