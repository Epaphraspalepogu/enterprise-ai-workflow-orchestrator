package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersionStatus;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WorkflowVersionTest {

    @Test
    void onlyDraftVersionCanBePublished() {
        WorkflowVersion version = new WorkflowVersion(
                new Version(1, 0, 0),
                WorkflowVersionStatus.DRAFT,
                Instant.now(),
                List.of(),
                List.of()
        );

        assertEquals(WorkflowVersionStatus.PUBLISHED, version.publish().status());
    }

    @Test
    void nonDraftVersionCannotBePublished() {
        WorkflowVersion version = new WorkflowVersion(
                new Version(1, 0, 0),
                WorkflowVersionStatus.PUBLISHED,
                Instant.now(),
                List.of(),
                List.of()
        );

        assertThrows(IllegalStateException.class, version::publish);
    }
}