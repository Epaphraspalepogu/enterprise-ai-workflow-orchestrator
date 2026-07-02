package com.orchestrator.platform.agentruntime.tool;

import java.util.List;

public record ToolPlan(List<String> plannedToolIds) {
    public ToolPlan {
        plannedToolIds = plannedToolIds == null ? List.of() : List.copyOf(plannedToolIds);
    }
}