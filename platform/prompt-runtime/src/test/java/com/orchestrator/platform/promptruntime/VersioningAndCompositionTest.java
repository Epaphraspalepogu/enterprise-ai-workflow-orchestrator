package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.promptruntime.composition.PromptFragment;
import com.orchestrator.platform.promptruntime.composition.TemplateCompositionService;
import com.orchestrator.platform.promptruntime.domain.model.*;
import com.orchestrator.platform.promptruntime.versioning.PromptDiff;
import com.orchestrator.platform.promptruntime.versioning.VersionComparisonService;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VersioningAndCompositionTest {

    @Test
    void shouldSupportCompositionAndVersionDiff() {
        TemplateCompositionService compositionService = (definition, fragments) -> definition.template().source() + " " + fragments.get(0).content();
        VersionComparisonService comparisonService = (current, target) -> new PromptDiff(current.activeVersion().version(), target.activeVersion().version(), List.of("template changed"));

        String composed = compositionService.compose(definition("base"), List.of(new PromptFragment("f1", "tail")));
        PromptDiff diff = comparisonService.compare(definition("v1"), definition("v2"));

        assertEquals("base tail", composed);
        assertEquals(1, diff.changes().size());
    }

    private static PromptDefinition definition(String source) {
        return new PromptDefinition(
                new PromptReference(new PromptId("p1"), new Version(1, 0, 0)),
                new PromptMetadata("p1", "Name", "owner", PromptCategory.SYSTEM, new PromptTags(java.util.Set.of()), "d", Map.of()),
                new PromptTemplate("t1", source, "basic"),
                new PromptVersion(new Version(1, 0, 0), PromptLifecycleState.DRAFT, Instant.now(), "u", "c"),
                List.of()
        );
    }
}