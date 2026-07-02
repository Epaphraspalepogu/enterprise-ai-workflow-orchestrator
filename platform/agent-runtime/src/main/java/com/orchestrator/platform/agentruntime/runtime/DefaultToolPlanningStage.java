package com.orchestrator.platform.agentruntime.runtime;

import com.orchestrator.platform.agentruntime.application.pipeline.ToolPlanningStage;
import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.tool.ToolContext;
import com.orchestrator.platform.agentruntime.tool.ToolPlan;
import com.orchestrator.platform.agentruntime.tool.ToolPolicy;
import com.orchestrator.platform.agentruntime.tool.ToolResolver;

import java.util.Set;

public final class DefaultToolPlanningStage implements ToolPlanningStage {

    private final ToolResolver toolResolver;

    public DefaultToolPlanningStage(ToolResolver toolResolver) {
        this.toolResolver = toolResolver;
    }

    @Override
    public ToolPlan plan(AgentContext context) {
        ToolContext toolContext = new ToolContext(context.executionId(), "agent-node", context.workflowVariables());
        ToolPolicy toolPolicy = new ToolPolicy(Set.of(), false);
        return new ToolPlan(toolResolver.resolveCapabilities(toolContext, toolPolicy).stream().map(capability -> capability.name()).toList());
    }
}