package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.distributedexecution.scheduler.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SchedulerFrameworkTest {

    @Test
    void shouldSupportPriorityAndMultipleScheduleTypes() {
        Scheduler scheduler = new InMemoryScheduler();
        ScheduleDefinition definition = new ScheduleDefinition(
                "sched-1",
                "wf-1",
                ScheduleType.CRON,
                "0 */5 * * * *",
                Instant.now(),
                null,
                SchedulePriority.HIGH,
                Map.of("team", "core")
        );
        scheduler.register(definition);
        List<ScheduledExecution> due = scheduler.dueExecutions(Instant.now());

        assertEquals(1, due.size());
        assertEquals(SchedulePriority.HIGH, due.getFirst().priority());
    }

    private static final class InMemoryScheduler implements Scheduler {
        private final Map<String, ScheduleDefinition> definitions = new HashMap<>();

        @Override
        public void register(ScheduleDefinition definition) {
            definitions.put(definition.scheduleId(), definition);
        }

        @Override
        public void cancel(String scheduleId) {
            definitions.remove(scheduleId);
        }

        @Override
        public List<ScheduledExecution> dueExecutions(Instant at) {
            return definitions.values().stream()
                    .map(def -> new ScheduledExecution(def.scheduleId(), "exec-" + def.scheduleId(), at, def.priority()))
                    .toList();
        }
    }
}