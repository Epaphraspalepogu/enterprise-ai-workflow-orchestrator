package com.orchestrator.platform.toolruntime.providers;

public interface ToolProviderFactory {
    ToolProvider create(ProviderConfiguration configuration);
}