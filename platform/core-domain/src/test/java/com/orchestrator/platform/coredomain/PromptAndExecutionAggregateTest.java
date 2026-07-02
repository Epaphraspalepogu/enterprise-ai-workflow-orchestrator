package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.execution.ExecutionAggregate;
import com.orchestrator.platform.coredomain.prompt.PromptAggregate;
import com.orchestrator.platform.coredomain.prompt.PromptApprovalStatus;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.ExecutionStatus;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PromptAndExecutionAggregateTest {

    @Test
    void promptTemplateVariablesMustBeDeclared() {
        assertThrows(IllegalStateException.class, () -> new PromptAggregate(
                new PromptId("prompt_invalid"),
                new WorkspaceId("ws_1"),
                "Hello {{name}}",
                Set.of("other"),
                Set.of("tag"),
                Set.of("category"),
                new UserId("owner"),
                new Version(1, 0, 0),
                Instant.now()
        ));
    }

    @Test
    void promptShouldPublishAfterApproval() {
        PromptAggregate prompt = new PromptAggregate(
                new PromptId("prompt_ok"),
                new WorkspaceId("ws_1"),
                "Hello {{name}}",
                Set.of("name"),
                Set.of("tag"),
                Set.of("category"),
                new UserId("owner"),
                new Version(1, 0, 0),
                Instant.now()
        );
        prompt.submitForApproval();
        prompt.approve();
        prompt.publish(Instant.now());

        assertEquals(PromptApprovalStatus.PUBLISHED, prompt.status());
    }

    @Test
    void executionShouldEmitTerminalState() {
        ExecutionAggregate execution = new ExecutionAggregate(
                new ExecutionId("exe_1"),
                new WorkflowId("wf_1"),
                new Version(1, 0, 0),
                Map.of(),
                Map.of(),
                List.of("chk_1"),
                Instant.now()
        );

        execution.start(Instant.now());
        execution.fail("failure", Instant.now());

        assertEquals(ExecutionStatus.FAILED, execution.status());
    }
}