package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.modelrouting.ModelRequest;
import com.orchestrator.platform.agentruntime.modelrouting.ModelResponse;

public interface LlmExecutionStage {
    ModelResponse execute(ModelRequest request);
}