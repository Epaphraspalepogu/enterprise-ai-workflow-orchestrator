package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.LlmExecutionStage;
import com.orchestrator.platform.agentruntime.modelrouting.ModelRequest;
import com.orchestrator.platform.agentruntime.modelrouting.ModelResponse;
import com.orchestrator.platform.agentruntime.modelrouting.ModelRouter;

public final class DefaultLlmExecutionStage implements LlmExecutionStage {

    private final ModelRouter modelRouter;

    public DefaultLlmExecutionStage(ModelRouter modelRouter) {
        this.modelRouter = modelRouter;
    }

    @Override
    public ModelResponse execute(ModelRequest request) {
        return modelRouter.route(request);
    }
}