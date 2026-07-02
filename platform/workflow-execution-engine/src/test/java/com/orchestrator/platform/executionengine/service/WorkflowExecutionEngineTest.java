package com.orchestrator.platform.executionengine.service;

import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersionStatus;
import com.orchestrator.platform.executionengine.checkpoint.NoOpCheckpointManager;
import com.orchestrator.platform.executionengine.condition.SimpleConditionEvaluator;
import com.orchestrator.platform.executionengine.context.DefaultContextManager;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.event.ExecutionStarted;
import com.orchestrator.platform.executionengine.event.NodeCompleted;
import com.orchestrator.platform.executionengine.executor.StartEndNodeExecutor;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;
import com.orchestrator.platform.executionengine.pipeline.ExecutionPipeline;
import com.orchestrator.platform.executionengine.policy.EngineExecutionPolicy;
import com.orchestrator.platform.executionengine.retry.RetryCoordinator;
import com.orchestrator.platform.executionengine.retry.RetryPolicy;
import com.orchestrator.platform.executionengine.retry.RetryStrategyType;
import com.orchestrator.platform.executionengine.state.ExecutionEngineState;
import com.orchestrator.platform.executionengine.timeout.TimeoutManager;
import com.orchestrator.platform.executionengine.timeout.TimeoutPolicy;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorkflowExecutionEngineTest {

    @Test
    void shouldExecuteWorkflowToCompletion() {
        WorkflowVersion version = workflowVersion();
        ArrayList<com.orchestrator.platform.executionengine.event.ExecutionEngineEvent> events = new ArrayList<>();
        WorkflowExecutionEngine engine = new WorkflowExecutionEngine(
                new DefaultContextManager(),
                new SimpleConditionEvaluator(),
                List.of(new StartEndNodeExecutor(), new DelayNodeExecutor()),
                new ExecutionPipeline(List.of(), List.of(), List.of(), List.of(), List.of()),
                new RetryCoordinator(),
                new TimeoutManager(),
                new NoOpCheckpointManager(),
                List.of(events::add),
                List.of()
        );

        WorkflowExecutionResult result = engine.execute(
                version,
                new ExecutionMetadata(
                        new ExecutionId("exec-1"),
                        new WorkflowId("wf-1"),
                        new Version(1, 0, 0),
                        "corr-1",
                        "trace-1",
                        "tenant-1",
                        "user-1",
                        EnvironmentName.DEVELOPMENT
                ),
                Map.of(),
                new EngineExecutionPolicy(
                        new RetryPolicy(2, Duration.ofMillis(50), RetryStrategyType.FIXED),
                        new TimeoutPolicy(Duration.ofMinutes(1), Duration.ofMinutes(5), Duration.ofMinutes(10)),
                        100
                )
        );

        assertEquals(ExecutionEngineState.COMPLETED, result.state());
        assertEquals("task-1", result.context().variables().get("executedNode"));
        assertTrue(events.stream().anyMatch(ExecutionStarted.class::isInstance));
        assertTrue(events.stream().anyMatch(NodeCompleted.class::isInstance));
    }

    private static WorkflowVersion workflowVersion() {
        WorkflowNode start = new WorkflowNode(
                new NodeId("start"),
                NodeType.START,
                "start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode task = new WorkflowNode(
                new NodeId("task-1"),
                NodeType.DELAY,
                "task",
                new WorkflowNodeConfiguration.DelayNodeConfiguration(Duration.ofMillis(1)));
        WorkflowNode end = new WorkflowNode(
                new NodeId("end"),
                NodeType.END,
                "end",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        WorkflowEdge e1 = new WorkflowEdge(start.nodeId(), task.nodeId(), null, "start-to-task", 0);
        WorkflowEdge e2 = new WorkflowEdge(task.nodeId(), end.nodeId(), new Expression("true"), "task-to-end", 0);

        return new WorkflowVersion(
                new Version(1, 0, 0),
                WorkflowVersionStatus.DRAFT,
                Instant.now(),
                List.of(start, task, end),
                List.of(e1, e2)
        );
    }

    private static final class DelayNodeExecutor implements NodeExecutor {
        @Override
        public boolean supports(WorkflowNode node) {
            return node.type() == NodeType.DELAY;
        }

        @Override
        public NodeExecutionResult execute(WorkflowNode node, com.orchestrator.platform.executionengine.context.ExecutionContext context) {
            return NodeExecutionResult.success(Map.of("executedNode", node.nodeId().value()));
        }
    }
}