package com.orchestrator.platform.promptruntime;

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
import com.orchestrator.platform.promptruntime.domain.model.*;
import com.orchestrator.platform.promptruntime.execution.*;
import com.orchestrator.platform.promptruntime.registry.PromptRegistry;
import com.orchestrator.platform.promptruntime.runtime.PromptRuntime;
import com.orchestrator.platform.promptruntime.versioning.PromptVersionHistory;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutionEngineIntegrationTest {

    @Test
    void shouldExecutePromptNodeThroughRuntimeExecutor() {
        PromptRuntime runtime = (definition, variables, context) -> new PromptOutput("Hello world", variables.values(), 11);
        PromptRegistry registry = new PromptRegistry() {
            @Override
            public PromptDefinition resolve(PromptReference reference) {
                return definition(reference);
            }

            @Override
            public PromptVersionHistory history(String promptId) {
                return new PromptVersionHistory(List.of());
            }

            @Override
            public List<PromptDefinition> listByCategory(String category) {
                return List.of();
            }
        };
        ArrayList<String> events = new ArrayList<>();
        PromptNodeExecutor executor = new PromptNodeExecutor(runtime, registry, new ExecutionContextMapper(), new NodeResultMapper(), event -> events.add(event.eventName()));

        WorkflowNode node = new WorkflowNode(new NodeId("prompt-1"), NodeType.PROMPT, "Prompt Node", new WorkflowNodeConfiguration.PromptNodeConfiguration(new PromptReference(new PromptId("p1"), new Version(1, 0, 0))));
        ExecutionContext context = ExecutionContext.initialize(
                new ExecutionMetadata(new ExecutionId("exec-1"), new WorkflowId("wf-1"), new Version(1, 0, 0), "corr", "trace", "tenant", "user", EnvironmentName.DEVELOPMENT),
                Map.of("name", "world"),
                Instant.now());

        NodeExecutionResult result = executor.execute(node, context);

        assertEquals("Hello world", result.outputVariables().get("renderedPrompt"));
        assertEquals(2, events.size());
    }

    private static PromptDefinition definition(PromptReference reference) {
        return new PromptDefinition(reference,
                new PromptMetadata("p1", "Greeting", "owner", PromptCategory.AGENT, new PromptTags(java.util.Set.of()), "d", Map.of()),
                new PromptTemplate("t1", "Hello {{name}}", "basic"),
                new PromptVersion(new Version(1, 0, 0), PromptLifecycleState.PUBLISHED, Instant.now(), "u", "c"),
                List.of());
    }
}