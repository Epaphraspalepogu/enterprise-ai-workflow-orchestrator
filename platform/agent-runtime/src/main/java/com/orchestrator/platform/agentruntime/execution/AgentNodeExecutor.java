package com.orchestrator.platform.agentruntime.execution;

import com.orchestrator.platform.agentruntime.domain.model.AgentCapabilities;
import com.orchestrator.platform.agentruntime.domain.model.AgentConfiguration;
import com.orchestrator.platform.agentruntime.domain.model.AgentDefinition;
import com.orchestrator.platform.agentruntime.domain.model.AgentInput;
import com.orchestrator.platform.agentruntime.domain.model.AgentMetadata;
import com.orchestrator.platform.agentruntime.domain.model.AgentPolicySet;
import com.orchestrator.platform.agentruntime.domain.model.AgentVariable;
import com.orchestrator.platform.agentruntime.runtime.AgentRuntime;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

public final class AgentNodeExecutor implements NodeExecutor {

    private final AgentRuntime agentRuntime;
    private final ExecutionContextMapper contextMapper;
    private final NodeResultMapper nodeResultMapper;
    private final AgentRuntimeEventPublisher eventPublisher;

    public AgentNodeExecutor(AgentRuntime agentRuntime,
                             ExecutionContextMapper contextMapper,
                             NodeResultMapper nodeResultMapper,
                             AgentRuntimeEventPublisher eventPublisher) {
        this.agentRuntime = agentRuntime;
        this.contextMapper = contextMapper;
        this.nodeResultMapper = nodeResultMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public boolean supports(WorkflowNode node) {
        return node.type() == NodeType.AGENT;
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        if (!(node.configuration() instanceof WorkflowNodeConfiguration.AgentNodeConfiguration config)) {
            throw new IllegalStateException("agent node configuration expected");
        }

        eventPublisher.publish(new AgentRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "agent.node.started", Instant.now()));

        AgentDefinition definition = new AgentDefinition(
                config.agent(),
                config.prompt(),
                new AgentMetadata(config.agent().agentId().value(), node.label(), "unknown", "moderate", Set.of(), Map.of()),
                new AgentConfiguration(config.timeout().value(), config.retryPolicy().maxAttempts(), "default", Map.of()),
                new AgentCapabilities(Set.of(), Set.of("CONVERSATION"), Set.of("json"), false),
                new AgentPolicySet(Set.of(), Set.of()),
                Map.of("input", new AgentVariable("input", context.variables(), false))
        );

        AgentInput input = new AgentInput(context.variables(), Map.of("nodeId", node.nodeId().value()));
        var result = agentRuntime.execute(definition, contextMapper.toAgentContext(context), input);

        eventPublisher.publish(new AgentRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "agent.node.completed", Instant.now()));

        return nodeResultMapper.toNodeResult(result);
    }
}