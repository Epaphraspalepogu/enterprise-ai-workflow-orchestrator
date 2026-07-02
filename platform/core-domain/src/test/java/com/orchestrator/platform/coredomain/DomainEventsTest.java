package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DomainEventsTest {

    @Test
    void workflowPublishedEventNameShouldBeStable() {
        DomainEvents.WorkflowPublished event = new DomainEvents.WorkflowPublished(
                "wf_1",
                new Version(1, 0, 0),
                "ten_1",
                "ws_1",
                "proj_1",
                Instant.now()
        );

        assertEquals("workflow.published.v1", event.eventName());
    }
}