package com.orchestrator.platform.agentruntime.tool;

import java.util.List;

public interface ToolResolver {
    List<ToolCapability> resolveCapabilities(ToolContext context, ToolPolicy policy);
}