package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.domain.model.AgentExecutionResult;
import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;
import com.orchestrator.platform.agentruntime.domain.model.AgentState;
import com.orchestrator.platform.agentruntime.domain.model.AgentStatistics;
import com.orchestrator.platform.agentruntime.execution.AgentNodeExecutor;
import com.orchestrator.platform.agentruntime.execution.ExecutionContextMapper;
import com.orchestrator.platform.agentruntime.execution.NodeResultMapper;
import com.orchestrator.platform.agentruntime.runtime.AgentRuntime;
import com.orchestrator.platform.coredomain.valueobject.AgentId;
import com.orchestrator.platform.coredomain.valueobject.AgentReference;
import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionEngineIntegrationTest {

    @Test
    void shouldExecuteAgentNodeThroughRuntimeExecutor() {
        AgentRuntime runtime = (definition, context, input) -> new AgentExecutionResult(
                AgentState.COMPLETED,
                new AgentOutput(Map.of("result", "ok"), "done", 0.9d),
                AgentStatistics.empty(),
                "done",
                null
        );

        ArrayList<String> events = new ArrayList<>();
        AgentNodeExecutor executor = new AgentNodeExecutor(
                runtime,
                new ExecutionContextMapper(),
                new NodeResultMapper(),
                event -> events.add(event.name())
        );

        WorkflowNode node = new WorkflowNode(
                new NodeId("agent-node-1"),
                NodeType.AGENT,
                "Agent Node",
                new WorkflowNodeConfiguration.AgentNodeConfiguration(
                        new AgentReference(new AgentId("agent-1"), new Version(1, 0, 0)),
                        new PromptReference(new PromptId("prompt-1"), new Version(1, 0, 0)),
                        new com.orchestrator.platform.coredomain.valueobject.RetryPolicy(2, Duration.ofMillis(10), com.orchestrator.platform.coredomain.valueobject.RetryPolicy.BackoffMode.FIXED),
                        new com.orchestrator.platform.coredomain.valueobject.Timeout(Duration.ofSeconds(10))
                )
        );

        ExecutionContext executionContext = ExecutionContext.initialize(
                new ExecutionMetadata(
                        new ExecutionId("exec-1"),
                        new WorkflowId("wf-1"),
                        new Version(1, 0, 0),
                        "corr",
                        "trace",
                        "tenant",
                        "user",
                        EnvironmentName.DEVELOPMENT
                ),
                Map.of("input", "data"),
                Instant.now()
        );

        NodeExecutionResult result = executor.execute(node, executionContext);

        assertEquals("ok", result.outputVariables().get("result"));
        assertEquals(2, events.size());
    }
}