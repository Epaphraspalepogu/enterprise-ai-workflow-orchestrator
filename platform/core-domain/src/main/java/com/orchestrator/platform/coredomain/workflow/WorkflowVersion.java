package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.coredomain.valueobject.Version;

import java.time.Instant;
import java.util.List;

public final class WorkflowVersion implements Comparable<WorkflowVersion> {

    private final Version version;
    private final WorkflowVersionStatus status;
    private final Instant createdAt;
    private final List<WorkflowNode> nodes;
    private final List<WorkflowEdge> edges;

    public WorkflowVersion(Version version,
                           WorkflowVersionStatus status,
                           Instant createdAt,
                           List<WorkflowNode> nodes,
                           List<WorkflowEdge> edges) {
        this.version = version;
        this.status = status;
        this.createdAt = createdAt;
        this.nodes = List.copyOf(nodes);
        this.edges = List.copyOf(edges);
    }

    public Version version() {
        return version;
    }

    public WorkflowVersionStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public List<WorkflowNode> nodes() {
        return nodes;
    }

    public List<WorkflowEdge> edges() {
        return edges;
    }

    public WorkflowVersion publish() {
        if (status != WorkflowVersionStatus.DRAFT) {
            throw new IllegalStateException("only draft versions can be published");
        }
        return new WorkflowVersion(version, WorkflowVersionStatus.PUBLISHED, createdAt, nodes, edges);
    }

    public WorkflowVersion deprecate() {
        if (status != WorkflowVersionStatus.PUBLISHED) {
            throw new IllegalStateException("only published versions can be deprecated");
        }
        return new WorkflowVersion(version, WorkflowVersionStatus.DEPRECATED, createdAt, nodes, edges);
    }

    public WorkflowVersion archive() {
        return new WorkflowVersion(version, WorkflowVersionStatus.ARCHIVED, createdAt, nodes, edges);
    }

    public WorkflowVersion rollbackDraft() {
        return new WorkflowVersion(version, WorkflowVersionStatus.DRAFT, createdAt, nodes, edges);
    }

    @Override
    public int compareTo(WorkflowVersion other) {
        return this.version.compareTo(other.version);
    }
}