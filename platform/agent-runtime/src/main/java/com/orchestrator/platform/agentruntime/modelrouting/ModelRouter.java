package com.orchestrator.platform.agentruntime.modelrouting;

public interface ModelRouter {
    ModelSelection selectModel(ModelRequest request);

    ModelResponse route(ModelRequest request);
}