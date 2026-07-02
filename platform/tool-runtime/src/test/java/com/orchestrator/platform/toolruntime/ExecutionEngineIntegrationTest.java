package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.SecretReference;
import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.ToolReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolState;
import com.orchestrator.platform.toolruntime.execution.ExecutionContextMapper;
import com.orchestrator.platform.toolruntime.execution.NodeResultMapper;
import com.orchestrator.platform.toolruntime.execution.ToolNodeExecutor;
import com.orchestrator.platform.toolruntime.message.JsonResponsePayload;
import com.orchestrator.platform.toolruntime.runtime.ToolRuntime;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionEngineIntegrationTest {

    @Test
    void shouldExecuteToolNodeThroughToolRuntime() {
        ToolRuntime runtime = request -> ToolExecutionResult.success(
                new com.orchestrator.platform.toolruntime.domain.model.ToolResponse(true, new JsonResponsePayload(Map.of("result", "ok")), "done", Map.of()),
                com.orchestrator.platform.toolruntime.domain.model.ToolStatistics.empty());
        ArrayList<String> events = new ArrayList<>();
        ToolNodeExecutor executor = new ToolNodeExecutor(runtime, new ExecutionContextMapper(), new NodeResultMapper(), event -> events.add(event.eventName()));

        WorkflowNode node = new WorkflowNode(
                new NodeId("tool-node-1"),
                NodeType.TOOL,
                "Tool Node",
                new WorkflowNodeConfiguration.ToolNodeConfiguration(
                        new ToolReference(new ToolId("tool-1"), new Version(1, 0, 0)),
                        new SecretReference("secret-key", new WorkspaceId("ws-1")),
                        new com.orchestrator.platform.coredomain.valueobject.RetryPolicy(2, Duration.ofMillis(10), com.orchestrator.platform.coredomain.valueobject.RetryPolicy.BackoffMode.FIXED),
                        new com.orchestrator.platform.coredomain.valueobject.Timeout(Duration.ofSeconds(10))
                )
        );
        ExecutionContext context = ExecutionContext.initialize(
                new ExecutionMetadata(new ExecutionId("exec-1"), new WorkflowId("wf-1"), new Version(1, 0, 0), "corr", "trace", "tenant", "user", EnvironmentName.DEVELOPMENT),
                Map.of("value", 1),
                Instant.now());

        NodeExecutionResult result = executor.execute(node, context);

        assertEquals("ok", result.outputVariables().get("result"));
        assertEquals(2, events.size());
    }
}