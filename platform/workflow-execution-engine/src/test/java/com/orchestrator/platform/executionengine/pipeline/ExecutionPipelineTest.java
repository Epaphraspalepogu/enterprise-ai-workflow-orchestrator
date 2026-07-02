package com.orchestrator.platform.executionengine.pipeline;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionPipelineTest {

    @Test
    void shouldExecuteMiddlewareAndInterceptorsInOrder() {
        List<String> calls = new ArrayList<>();
        ExecutionPipeline pipeline = new ExecutionPipeline(
                List.of(),
                List.of(context -> context.withMetadataValue("enriched", true)),
                List.of(new ExecutionInterceptor() {
                    @Override
                    public void before(WorkflowNode node, ExecutionContext context) {
                        calls.add("before");
                    }

                    @Override
                    public void after(WorkflowNode node, ExecutionContext context, NodeExecutionResult result) {
                        calls.add("after");
                    }
                }),
                List.of((node, context, next) -> {
                    calls.add("middleware");
                    return next.proceed(node, context);
                }),
                List.of()
        );

        WorkflowNode node = new WorkflowNode(
                new NodeId("n1"),
                NodeType.DELAY,
                "delay",
                new WorkflowNodeConfiguration.DelayNodeConfiguration(Duration.ofSeconds(1))
        );
        ExecutionMetadata metadata = new ExecutionMetadata(
                new com.orchestrator.platform.coredomain.valueobject.ExecutionId("e1"),
                new com.orchestrator.platform.coredomain.valueobject.WorkflowId("w1"),
                new com.orchestrator.platform.coredomain.valueobject.Version(1, 0, 0),
                "corr",
                "trace",
                "tenant",
                "user",
                com.orchestrator.platform.coredomain.valueobject.EnvironmentName.DEVELOPMENT
        );
        ExecutionContext context = ExecutionContext.initialize(metadata, Map.of(), Instant.now());

        NodeExecutionResult result = pipeline.execute(node, context, (ignored, ignoredContext) -> {
            calls.add("terminal");
            return NodeExecutionResult.success(Map.of("x", 1));
        }).result();

        assertEquals(NodeExecutionResult.success(Map.of("x", 1)).status(), result.status());
        assertEquals(List.of("before", "middleware", "terminal", "after"), calls);
    }
}