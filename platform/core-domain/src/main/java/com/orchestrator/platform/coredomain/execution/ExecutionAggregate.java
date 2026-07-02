package com.orchestrator.platform.coredomain.execution;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.ExecutionId;
import com.orchestrator.platform.coredomain.valueobject.ExecutionStatus;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExecutionAggregate extends AggregateRoot {

    private final ExecutionId executionId;
    private final WorkflowId workflowId;
    private final Version workflowVersion;
    private final Map<String, Object> executionContext;
    private final Map<String, Object> variables;
    private final List<String> checkpointReferences;
    private ExecutionStatus status;
    private Instant startedTime;
    private Instant completedTime;
    private String failureInformation;

    public ExecutionAggregate(ExecutionId executionId,
                              WorkflowId workflowId,
                              Version workflowVersion,
                              Map<String, Object> executionContext,
                              Map<String, Object> variables,
                              List<String> checkpointReferences,
                              Instant createdAt) {
        super(new EntityId(executionId.value()), 0L, createdAt, "system");
        this.executionId = executionId;
        this.workflowId = workflowId;
        this.workflowVersion = workflowVersion;
        this.executionContext = new HashMap<>(executionContext);
        this.variables = new HashMap<>(variables);
        this.checkpointReferences = List.copyOf(checkpointReferences);
        this.status = ExecutionStatus.CREATED;
    }

    public void start(Instant when) {
        if (status != ExecutionStatus.CREATED) {
            throw new IllegalStateException("execution can only start from CREATED");
        }
        status = ExecutionStatus.STARTED;
        startedTime = when;
        registerEvent(new DomainEvents.ExecutionStarted(executionId.value(), workflowId.value(), "tenant", "workspace", "project", when));
    }

    public void complete(Instant when) {
        if (status != ExecutionStatus.STARTED && status != ExecutionStatus.PAUSED) {
            throw new IllegalStateException("execution can only complete from STARTED or PAUSED");
        }
        status = ExecutionStatus.COMPLETED;
        completedTime = when;
        registerEvent(new DomainEvents.ExecutionCompleted(executionId.value(), status, "tenant", "workspace", "project", when));
    }

    public void fail(String reason, Instant when) {
        if (status == ExecutionStatus.COMPLETED || status == ExecutionStatus.FAILED) {
            throw new IllegalStateException("execution already terminal");
        }
        status = ExecutionStatus.FAILED;
        completedTime = when;
        failureInformation = reason;
        registerEvent(new DomainEvents.ExecutionFailed(executionId.value(), reason, "tenant", "workspace", "project", when));
    }

    public ExecutionStatus status() {
        return status;
    }

    public String failureInformation() {
        return failureInformation;
    }
}