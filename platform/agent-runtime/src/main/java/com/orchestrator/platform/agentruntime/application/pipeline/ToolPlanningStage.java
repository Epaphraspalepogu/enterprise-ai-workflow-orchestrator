package com.orchestrator.platform.agentruntime.application.pipeline;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.tool.ToolPlan;

public interface ToolPlanningStage {
    ToolPlan plan(AgentContext context);
}