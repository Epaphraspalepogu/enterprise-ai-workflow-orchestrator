package com.orchestrator.platform.toolruntime.providers;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;

public interface ToolProvider {
    ProviderMetadata metadata();

    ProviderCapabilities capabilities();

    boolean supports(ToolRequest request);

    ToolResponse execute(ToolRequest request);
}