package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.coredomain.valueobject.EnvironmentName;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.KnowledgeSourceReference;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.execution.ExecutionContextMapper;
import com.orchestrator.platform.knowledgememoryruntime.execution.KnowledgeMemoryEventPublisher;
import com.orchestrator.platform.knowledgememoryruntime.execution.KnowledgeNodeExecutor;
import com.orchestrator.platform.knowledgememoryruntime.execution.MemoryNodeExecutor;
import com.orchestrator.platform.knowledgememoryruntime.execution.NodeResultMapper;
import com.orchestrator.platform.knowledgememoryruntime.runtime.KnowledgeMemoryRuntime;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionEngineIntegrationTest {

    @Test
    void shouldExecuteMemoryAndKnowledgeNodesThroughPluggableExecutors() {
        KnowledgeMemoryRuntime runtime = request -> new RuntimeContext(null, new com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext(request.query(), List.of(), Map.of()), Map.of(), Map.of(), Map.of(), Map.of(), List.of("segment"));
        ArrayList<String> events = new ArrayList<>();
        KnowledgeMemoryEventPublisher publisher = event -> events.add(event.eventName());

        MemoryNodeExecutor memoryExecutor = new MemoryNodeExecutor(runtime, new ExecutionContextMapper(), new NodeResultMapper(), publisher);
        KnowledgeNodeExecutor knowledgeExecutor = new KnowledgeNodeExecutor(runtime, new ExecutionContextMapper(), new NodeResultMapper(), publisher);

        ExecutionContext context = ExecutionContext.initialize(
                new ExecutionMetadata(new ExecutionId("exec-1"), new WorkflowId("wf-1"), new Version(1, 0, 0), "corr", "trace", "tenant", "user", EnvironmentName.DEVELOPMENT),
                Map.of("input", "value"),
                Instant.now());

        WorkflowNode memoryNode = new WorkflowNode(new NodeId("memory-1"), NodeType.MEMORY, "Memory Node", new WorkflowNodeConfiguration.MemoryNodeConfiguration("conversation"));
        WorkflowNode knowledgeNode = new WorkflowNode(new NodeId("knowledge-1"), NodeType.KNOWLEDGE, "Knowledge Node", new WorkflowNodeConfiguration.KnowledgeNodeConfiguration(new KnowledgeSourceReference("source-1")));

        NodeExecutionResult memoryResult = memoryExecutor.execute(memoryNode, context);
        NodeExecutionResult knowledgeResult = knowledgeExecutor.execute(knowledgeNode, context);

        assertEquals(1, ((List<?>) memoryResult.outputVariables().get("contextSegments")).size());
        assertEquals(1, ((List<?>) knowledgeResult.outputVariables().get("contextSegments")).size());
        assertEquals(4, events.size());
    }
}