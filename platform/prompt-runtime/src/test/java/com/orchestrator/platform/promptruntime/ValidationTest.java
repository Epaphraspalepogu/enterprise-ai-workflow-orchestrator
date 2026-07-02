package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.promptruntime.domain.model.*;
import com.orchestrator.platform.promptruntime.runtime.ValidationStage;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationTest {

    @Test
    void shouldFailOnMissingRequiredVariable() {
        ValidationStage stage = (definition, variables, renderedPrompt) -> {
            if (!renderedPrompt.contains("{{") && !variables.values().containsKey("name")) {
                throw new IllegalStateException("missing variable: name");
            }
        };

        assertThrows(IllegalStateException.class,
                () -> stage.validate(definition(), new PromptVariables(Map.of()), "Hello"));
    }

    private static PromptDefinition definition() {
        return new PromptDefinition(
                new PromptReference(new PromptId("p1"), new Version(1, 0, 0)),
                new PromptMetadata("p1", "Name", "owner", PromptCategory.SYSTEM, new PromptTags(java.util.Set.of()), "d", Map.of()),
                new PromptTemplate("t1", "Hello {{name}}", "basic"),
                new PromptVersion(new Version(1, 0, 0), PromptLifecycleState.DRAFT, Instant.now(), "u", "c"),
                List.of()
        );
    }
}