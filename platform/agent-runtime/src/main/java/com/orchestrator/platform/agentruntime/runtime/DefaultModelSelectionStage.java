package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.ModelSelectionStage;
import com.orchestrator.platform.agentruntime.modelrouting.ModelRequest;
import com.orchestrator.platform.agentruntime.modelrouting.ModelRouter;
import com.orchestrator.platform.agentruntime.modelrouting.ModelSelection;

public final class DefaultModelSelectionStage implements ModelSelectionStage {

    private final ModelRouter modelRouter;

    public DefaultModelSelectionStage(ModelRouter modelRouter) {
        this.modelRouter = modelRouter;
    }

    @Override
    public ModelSelection select(ModelRequest request) {
        return modelRouter.selectModel(request);
    }
}