package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.promptruntime.domain.model.*;
import com.orchestrator.platform.promptruntime.governance.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GovernanceTest {

    @Test
    void shouldRequireApprovalWhenPublishingRuleDemandsIt() {
        PromptGovernanceService governanceService = (definition, rules, approvals) -> {
            boolean approvalRequired = rules.stream().anyMatch(PublishingRule::approvalRequired);
            if (approvalRequired && approvals.isEmpty()) {
                throw new IllegalStateException("approval required");
            }
        };

        assertDoesNotThrow(() -> governanceService.validatePublishing(definition(), List.of(new PublishingRule("r1", "require approval", true)), List.of(new ApprovalRecord("a", "approve", "ok", Instant.now()))));
        assertThrows(IllegalStateException.class,
                () -> governanceService.validatePublishing(definition(), List.of(new PublishingRule("r1", "require approval", true)), List.of()));
    }

    private static PromptDefinition definition() {
        return new PromptDefinition(
                new PromptReference(new PromptId("p1"), new Version(1, 0, 0)),
                new PromptMetadata("p1", "Name", "owner", PromptCategory.SYSTEM, new PromptTags(java.util.Set.of()), "d", Map.of()),
                new PromptTemplate("t1", "Hello", "basic"),
                new PromptVersion(new Version(1, 0, 0), PromptLifecycleState.APPROVED, Instant.now(), "u", "c"),
                List.of());
    }
}