package com.orchestrator.platform.agentruntime.modelrouting;

import java.util.List;

public final class DefaultModelRouter implements ModelRouter {

    private final List<ModelProvider> providers;
    private final ModelSelectionPolicy selectionPolicy;

    public DefaultModelRouter(List<ModelProvider> providers, ModelSelectionPolicy selectionPolicy) {
        this.providers = List.copyOf(providers);
        this.selectionPolicy = selectionPolicy;
    }

    @Override
    public ModelSelection selectModel(ModelRequest request) {
        ModelProvider provider = selectionPolicy.select(request, providers.stream().filter(p -> p.supports(request)).toList());
        return new ModelSelection(provider.metadata(), provider.capabilities());
    }

    @Override
    public ModelResponse route(ModelRequest request) {
        ModelProvider provider = selectionPolicy.select(request, providers.stream().filter(p -> p.supports(request)).toList());
        return provider.infer(request);
    }
}