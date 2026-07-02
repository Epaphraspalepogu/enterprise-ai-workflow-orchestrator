package com.orchestrator.platform.toolruntime.execution;

import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;
import com.orchestrator.platform.toolruntime.domain.model.ToolCapabilities;
import com.orchestrator.platform.toolruntime.domain.model.ToolConfiguration;
import com.orchestrator.platform.toolruntime.domain.model.ToolDefinition;
import com.orchestrator.platform.toolruntime.domain.model.ToolMetadata;
import com.orchestrator.platform.toolruntime.domain.model.ToolParameters;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolSchema;
import com.orchestrator.platform.toolruntime.message.JsonRequestPayload;
import com.orchestrator.platform.toolruntime.runtime.ToolRuntime;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Set;

public final class ToolNodeExecutor implements NodeExecutor {

    private final ToolRuntime toolRuntime;
    private final ExecutionContextMapper contextMapper;
    private final NodeResultMapper nodeResultMapper;
    private final ToolRuntimeEventPublisher eventPublisher;

    public ToolNodeExecutor(ToolRuntime toolRuntime,
                            ExecutionContextMapper contextMapper,
                            NodeResultMapper nodeResultMapper,
                            ToolRuntimeEventPublisher eventPublisher) {
        this.toolRuntime = toolRuntime;
        this.contextMapper = contextMapper;
        this.nodeResultMapper = nodeResultMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public boolean supports(WorkflowNode node) {
        return node.type() == NodeType.TOOL;
    }

    @Override
    public NodeExecutionResult execute(WorkflowNode node, ExecutionContext context) {
        if (!(node.configuration() instanceof WorkflowNodeConfiguration.ToolNodeConfiguration config)) {
            throw new IllegalStateException("tool node configuration expected");
        }

        eventPublisher.publish(new ToolRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "tool.node.started", Instant.now()));

        ToolDefinition definition = new ToolDefinition(
                config.tool(),
                new ToolMetadata(config.tool().toolId().value(), node.label(), "unknown", "generic", config.tool().version().toString(), Set.of(), Map.of()),
                new ToolCapabilities(Set.of(), Set.of(), Set.of("application/json"), false, false, false, false),
                new ToolConfiguration(config.timeout().value(), config.retryPolicy().maxAttempts(), "generic", Map.of()),
                new ToolSchema("{}", "{}")
        );
        ToolRequest request = new ToolRequest(
                definition,
                contextMapper.map(context, node.nodeId().value()),
                new ToolParameters(Map.of()),
                new JsonRequestPayload(context.variables()),
                Map.of()
        );

        var result = toolRuntime.execute(request);
        eventPublisher.publish(new ToolRuntimeEvent(context.metadata().executionId().value(), node.nodeId().value(), "tool.node.completed", Instant.now()));
        return nodeResultMapper.map(result);
    }
}