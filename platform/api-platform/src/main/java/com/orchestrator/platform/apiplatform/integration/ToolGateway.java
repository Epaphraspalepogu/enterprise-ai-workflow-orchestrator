package com.orchestrator.platform.apiplatform.integration;

import com.orchestrator.platform.toolruntime.discovery.ToolDiscoveryService;
import com.orchestrator.platform.toolruntime.runtime.ToolRuntime;

public interface ToolGateway {
    ToolRuntime runtime();

    ToolDiscoveryService discoveryService();
}