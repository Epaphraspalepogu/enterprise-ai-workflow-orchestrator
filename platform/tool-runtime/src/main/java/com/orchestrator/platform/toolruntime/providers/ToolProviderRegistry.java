package com.orchestrator.platform.toolruntime.providers;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;

import java.util.List;

public final class ToolProviderRegistry {

    private final List<ToolProvider> providers;

    public ToolProviderRegistry(List<ToolProvider> providers) {
        this.providers = List.copyOf(providers);
    }

    public ToolProvider resolve(ToolRequest request) {
        return providers.stream()
                .filter(provider -> provider.supports(request))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("no tool provider supports request"));
    }
}