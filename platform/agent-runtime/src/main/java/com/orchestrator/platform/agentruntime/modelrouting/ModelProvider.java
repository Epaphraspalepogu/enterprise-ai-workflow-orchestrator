package com.orchestrator.platform.agentruntime.modelrouting;

public interface ModelProvider {
    boolean supports(ModelRequest request);

    ModelMetadata metadata();

    ModelCapabilities capabilities();

    ModelResponse infer(ModelRequest request);
}