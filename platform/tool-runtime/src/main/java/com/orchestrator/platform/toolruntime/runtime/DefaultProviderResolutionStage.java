package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.pipeline.ProviderResolutionStage;
import com.orchestrator.platform.toolruntime.providers.ToolProvider;
import com.orchestrator.platform.toolruntime.providers.ToolProviderRegistry;

public final class DefaultProviderResolutionStage implements ProviderResolutionStage {

    private final ToolProviderRegistry providerRegistry;

    public DefaultProviderResolutionStage(ToolProviderRegistry providerRegistry) {
        this.providerRegistry = providerRegistry;
    }

    @Override
    public ToolProvider resolve(ToolRequest request) {
        return providerRegistry.resolve(request);
    }
}