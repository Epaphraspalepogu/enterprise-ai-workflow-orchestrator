package com.orchestrator.platform.workflowdefinition;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.workflowdefinition.port.WorkflowRepository;
import com.orchestrator.platform.workflowdefinition.port.WorkflowVersionRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

final class TestDoubles {

    private TestDoubles() {
    }

    static final class InMemoryWorkflowRepository implements WorkflowRepository {
        private final Map<String, WorkflowAggregate> store = new HashMap<>();

        @Override
        public WorkflowAggregate save(WorkflowAggregate workflowAggregate) {
            store.put(workflowAggregate.workflowId().value(), workflowAggregate);
            return workflowAggregate;
        }

        @Override
        public Optional<WorkflowAggregate> findById(WorkflowId workflowId) {
            return Optional.ofNullable(store.get(workflowId.value()));
        }

        @Override
        public void deleteById(WorkflowId workflowId) {
            store.remove(workflowId.value());
        }
    }

    static final class InMemoryVersionRepository implements WorkflowVersionRepository {
        private final Map<String, List<WorkflowVersion>> versions = new HashMap<>();

        @Override
        public List<WorkflowVersion> listVersions(WorkflowId workflowId) {
            return versions.getOrDefault(workflowId.value(), List.of());
        }

        @Override
        public void saveVersion(WorkflowId workflowId, WorkflowVersion workflowVersion) {
            versions.computeIfAbsent(workflowId.value(), ignored -> new ArrayList<>()).add(workflowVersion);
        }

        @Override
        public WorkflowVersion findVersion(WorkflowId workflowId, Version version) {
            return versions.getOrDefault(workflowId.value(), List.of())
                    .stream()
                    .filter(existing -> existing.version().equals(version))
                    .findFirst()
                    .orElseThrow();
        }
    }
}