package com.orchestrator.platform.domain;

import com.orchestrator.platform.common.id.EntityId;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AggregateRootTest {

    @Test
    void pullDomainEventsShouldDrainEvents() {
        DemoAggregate aggregate = new DemoAggregate(new EntityId("agg_1"));
        aggregate.emit();

        assertEquals(1, aggregate.pullDomainEvents().size());
        assertEquals(0, aggregate.pullDomainEvents().size());
    }

    private static final class DemoAggregate extends AggregateRoot {

        private DemoAggregate(EntityId id) {
            super(id, 0L, Instant.now(), "system");
        }

        private void emit() {
            registerEvent(new DemoDomainEvent());
        }
    }

    private record DemoDomainEvent() implements DomainEvent {
        @Override
        public String eventName() {
            return "demo.created.v1";
        }

        @Override
        public Instant occurredAt() {
            return Instant.now();
        }
    }
}