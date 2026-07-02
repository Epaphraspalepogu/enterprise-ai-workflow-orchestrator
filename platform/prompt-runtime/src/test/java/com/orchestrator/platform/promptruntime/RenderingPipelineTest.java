package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.promptruntime.domain.model.*;
import com.orchestrator.platform.promptruntime.runtime.DefaultRenderingPipeline;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RenderingPipelineTest {

    @Test
    void shouldExecuteRenderingStagesInOrder() {
        List<String> calls = new ArrayList<>();
        DefaultRenderingPipeline pipeline = new DefaultRenderingPipeline(
                (variables, context) -> {
                    calls.add("resolve");
                    return new PromptVariables(Map.of("name", "world"));
                },
                definition -> {
                    calls.add("compose");
                    return definition.template().source();
                },
                (prompt, variables) -> {
                    calls.add("conditional");
                    return prompt.replace("{{name}}", String.valueOf(variables.values().get("name")));
                },
                prompt -> {
                    calls.add("format");
                    return prompt.trim();
                },
                (definition, variables, renderedPrompt) -> calls.add("validate"),
                prompt -> {
                    calls.add("optimize");
                    return prompt;
                },
                (definition, variables, renderedPrompt) -> calls.add("policy"),
                String::length
        );

        PromptOutput output = pipeline.render(definition(), new PromptVariables(Map.of()), context());

        assertEquals(List.of("resolve", "compose", "conditional", "format", "validate", "optimize", "policy"), calls);
        assertEquals("Hello world", output.renderedPrompt());
    }

    private static PromptDefinition definition() {
        return new PromptDefinition(
                new PromptReference(new PromptId("p1"), new Version(1, 0, 0)),
                new PromptMetadata("p1", "Greeting", "team", PromptCategory.AGENT, new PromptTags(java.util.Set.of()), "desc", Map.of()),
                new PromptTemplate("t1", "Hello {{name}}", "basic"),
                new PromptVersion(new Version(1, 0, 0), PromptLifecycleState.DRAFT, Instant.now(), "author", "init"),
                List.of()
        );
    }

    private static PromptContext context() {
        return new PromptContext(Map.of(), Map.of(), Map.of(), Map.of(), Map.of());
    }
}