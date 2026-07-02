package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.common.id.EntityId;
import com.orchestrator.platform.coredomain.event.DomainEvents;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.domain.AggregateRoot;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static com.orchestrator.platform.coredomain.internal.DomainAssertions.requireNonBlank;

public final class WorkflowAggregate extends AggregateRoot {

    private final WorkflowId workflowId;
    private final WorkspaceId workspaceId;
    private String name;
    private String description;
    private WorkflowStatus status;
    private WorkflowTrigger trigger;
    private final Map<String, WorkflowVariable> variables;
    private final Map<String, String> metadata;
    private final List<WorkflowNode> nodes;
    private final List<WorkflowEdge> edges;
    private final Set<String> tags;
    private final UserId owner;
    private UserId updatedBy;
    private boolean enabled;
    private boolean deleted;
    private final List<WorkflowVersion> versions;

    public WorkflowAggregate(WorkflowId workflowId,
                             WorkspaceId workspaceId,
                             String name,
                             String description,
                             WorkflowTrigger trigger,
                             List<WorkflowNode> nodes,
                             List<WorkflowEdge> edges,
                             UserId owner,
                             UserId createdBy,
                             Instant createdAt) {
        super(new EntityId(workflowId.value()), 0L, createdAt, createdBy.value());
        this.workflowId = Objects.requireNonNull(workflowId, "workflowId must not be null");
        this.workspaceId = Objects.requireNonNull(workspaceId, "workspaceId must not be null");
        this.name = requireNonBlank(name, "workflowName");
        this.description = requireNonBlank(description, "workflowDescription");
        this.trigger = Objects.requireNonNull(trigger, "trigger must not be null");
        this.nodes = new ArrayList<>(nodes);
        this.edges = new ArrayList<>(edges);
        this.owner = Objects.requireNonNull(owner, "owner must not be null");
        this.updatedBy = createdBy;
        this.variables = new HashMap<>();
        this.metadata = new HashMap<>();
        this.tags = new HashSet<>();
        this.versions = new ArrayList<>();
        this.status = WorkflowStatus.DRAFT;
        this.enabled = false;
        this.deleted = false;
        validate();
        registerEvent(new DomainEvents.WorkflowCreated(workflowId.value(), "tenant", workspaceId.value(), "project", createdAt));
    }

    public WorkflowId workflowId() {
        return workflowId;
    }

    public WorkflowStatus status() {
        return status;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public WorkflowTrigger trigger() {
        return trigger;
    }

    public Map<String, WorkflowVariable> variables() {
        return Map.copyOf(variables);
    }

    public Map<String, String> metadata() {
        return Map.copyOf(metadata);
    }

    public List<WorkflowNode> nodes() {
        return List.copyOf(nodes);
    }

    public List<WorkflowEdge> edges() {
        return List.copyOf(edges);
    }

    public Set<String> tags() {
        return Set.copyOf(tags);
    }

    public UserId owner() {
        return owner;
    }

    public WorkspaceId workspaceId() {
        return workspaceId;
    }

    public UserId updatedBy() {
        return updatedBy;
    }

    public boolean enabled() {
        return enabled;
    }

    public boolean deleted() {
        return deleted;
    }

    public List<WorkflowVersion> versions() {
        return List.copyOf(versions);
    }

    public void publish(Version version, UserId actor, Instant when) {
        validate();
        WorkflowVersion draft = findVersion(version);
        WorkflowVersion published = draft.publish();
        replaceVersion(published);
        this.status = WorkflowStatus.PUBLISHED;
        this.updatedBy = actor;
        touch(when);
        registerEvent(new DomainEvents.WorkflowPublished(workflowId.value(), version, "tenant", workspaceId.value(), "project", when));
    }

    public void archive(UserId actor, Instant when) {
        if (status == WorkflowStatus.ARCHIVED) {
            return;
        }
        this.status = WorkflowStatus.ARCHIVED;
        this.enabled = false;
        this.updatedBy = actor;
        touch(when);
        registerEvent(new DomainEvents.WorkflowArchived(workflowId.value(), "tenant", workspaceId.value(), "project", when));
    }

    public void delete(UserId actor, Instant when) {
        if (deleted) {
            return;
        }
        archive(actor, when);
        deleted = true;
    }

    public WorkflowAggregate duplicate(WorkflowId duplicatedId, UserId actor, Instant when) {
        WorkflowAggregate copy = new WorkflowAggregate(
                duplicatedId,
                workspaceId,
                name + " (copy)",
                description,
                trigger,
                nodes,
                edges,
                owner,
                actor,
                when
        );
        copy.variables.putAll(this.variables);
        copy.metadata.putAll(this.metadata);
        copy.tags.addAll(this.tags);
        copy.versions.addAll(this.versions);
        return copy;
    }

    public void createVersion(Version version, UserId actor, Instant when) {
        boolean exists = versions.stream().anyMatch(existing -> existing.version().equals(version));
        if (exists) {
            throw new IllegalStateException("version already exists: " + version);
        }
        WorkflowVersion workflowVersion = new WorkflowVersion(version, WorkflowVersionStatus.DRAFT, when, nodes, edges);
        versions.add(workflowVersion);
        versions.sort(WorkflowVersion::compareTo);
        this.updatedBy = actor;
        touch(when);
        registerEvent(new DomainEvents.WorkflowVersionCreated(workflowId.value(), version, "tenant", workspaceId.value(), "project", when));
    }

    public void enable(UserId actor, Instant when) {
        if (status != WorkflowStatus.PUBLISHED) {
            throw new IllegalStateException("only published workflows can be enabled");
        }
        enabled = true;
        updatedBy = actor;
        touch(when);
    }

    public void disable(UserId actor, Instant when) {
        enabled = false;
        status = WorkflowStatus.DISABLED;
        updatedBy = actor;
        touch(when);
    }

    public void rollbackToVersion(Version version, UserId actor, Instant when) {
        WorkflowVersion target = findVersion(version);
        if (target.status() == WorkflowVersionStatus.ARCHIVED) {
            throw new IllegalStateException("cannot rollback to archived version");
        }
        replaceVersion(target.rollbackDraft());
        updatedBy = actor;
        touch(when);
    }

    public void validate() {
        validateNodeIds();
        validateStartAndEndNodeCount();
        validateEdgesReferenceKnownNodes();
        validateCyclesOnlyThroughLoopNodes();
    }

    public void updateMetadata(String name,
                               String description,
                               Map<String, String> metadata,
                               UserId actor,
                               Instant when) {
        assertNotDeleted();
        this.name = requireNonBlank(name, "workflowName");
        this.description = requireNonBlank(description, "workflowDescription");
        this.metadata.clear();
        this.metadata.putAll(metadata);
        this.updatedBy = actor;
        touch(when);
    }

    public void addNode(WorkflowNode node, UserId actor, Instant when) {
        assertNotDeleted();
        nodes.add(node);
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void removeNode(NodeId nodeId, UserId actor, Instant when) {
        assertNotDeleted();
        boolean removed = nodes.removeIf(node -> node.nodeId().equals(nodeId));
        if (!removed) {
            throw new IllegalStateException("node not found: " + nodeId.value());
        }
        edges.removeIf(edge -> edge.from().equals(nodeId) || edge.to().equals(nodeId));
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void updateNode(WorkflowNode node, UserId actor, Instant when) {
        assertNotDeleted();
        int index = findNodeIndex(node.nodeId());
        nodes.set(index, node);
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void moveNode(NodeId nodeId, int targetIndex, UserId actor, Instant when) {
        assertNotDeleted();
        if (targetIndex < 0 || targetIndex >= nodes.size()) {
            throw new IllegalStateException("target index out of range");
        }
        int sourceIndex = findNodeIndex(nodeId);
        WorkflowNode node = nodes.remove(sourceIndex);
        nodes.add(targetIndex, node);
        updatedBy = actor;
        touch(when);
    }

    public void configureNode(NodeId nodeId, WorkflowNodeConfiguration configuration, UserId actor, Instant when) {
        assertNotDeleted();
        int index = findNodeIndex(nodeId);
        WorkflowNode previous = nodes.get(index);
        nodes.set(index, new WorkflowNode(previous.nodeId(), previous.type(), previous.label(), configuration));
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void addEdge(WorkflowEdge edge, UserId actor, Instant when) {
        assertNotDeleted();
        edges.add(edge);
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void removeEdge(NodeId from, NodeId to, UserId actor, Instant when) {
        assertNotDeleted();
        boolean removed = edges.removeIf(edge -> edge.from().equals(from) && edge.to().equals(to));
        if (!removed) {
            throw new IllegalStateException("edge not found");
        }
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void updateEdge(WorkflowEdge updatedEdge, UserId actor, Instant when) {
        assertNotDeleted();
        int index = -1;
        for (int i = 0; i < edges.size(); i++) {
            WorkflowEdge edge = edges.get(i);
            if (edge.from().equals(updatedEdge.from()) && edge.to().equals(updatedEdge.to())) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new IllegalStateException("edge not found");
        }
        edges.set(index, updatedEdge);
        updatedBy = actor;
        touch(when);
        validate();
    }

    public void createVariable(WorkflowVariable variable, UserId actor, Instant when) {
        assertNotDeleted();
        if (variables.containsKey(variable.name())) {
            throw new IllegalStateException("variable already exists: " + variable.name());
        }
        variables.put(variable.name(), variable);
        updatedBy = actor;
        touch(when);
    }

    public void updateVariable(WorkflowVariable variable, UserId actor, Instant when) {
        assertNotDeleted();
        if (!variables.containsKey(variable.name())) {
            throw new IllegalStateException("variable not found: " + variable.name());
        }
        variables.put(variable.name(), variable);
        updatedBy = actor;
        touch(when);
    }

    public void deleteVariable(String variableName, UserId actor, Instant when) {
        assertNotDeleted();
        if (variables.remove(variableName) == null) {
            throw new IllegalStateException("variable not found: " + variableName);
        }
        updatedBy = actor;
        touch(when);
    }

    public void addTags(Set<String> tagsToAdd, UserId actor, Instant when) {
        assertNotDeleted();
        tags.addAll(tagsToAdd.stream().map(tag -> requireNonBlank(tag, "tag")).toList());
        updatedBy = actor;
        touch(when);
    }

    public void removeTags(Set<String> tagsToRemove, UserId actor, Instant when) {
        assertNotDeleted();
        tags.removeAll(tagsToRemove);
        updatedBy = actor;
        touch(when);
    }

    public Set<String> searchTags(String prefix) {
        assertNotDeleted();
        String normalized = requireNonBlank(prefix, "prefix").toLowerCase();
        return tags.stream().filter(tag -> tag.toLowerCase().contains(normalized)).collect(Collectors.toSet());
    }

    public WorkflowVersion cloneVersion(Version sourceVersion, Version targetVersion, UserId actor, Instant when) {
        WorkflowVersion source = findVersion(sourceVersion);
        boolean exists = versions.stream().anyMatch(existing -> existing.version().equals(targetVersion));
        if (exists) {
            throw new IllegalStateException("version already exists: " + targetVersion);
        }
        WorkflowVersion cloned = new WorkflowVersion(targetVersion, WorkflowVersionStatus.DRAFT, when, source.nodes(), source.edges());
        versions.add(cloned);
        versions.sort(WorkflowVersion::compareTo);
        updatedBy = actor;
        touch(when);
        return cloned;
    }

    public WorkflowVersion getVersion(Version version) {
        return findVersion(version);
    }

    private void validateNodeIds() {
        Set<NodeId> ids = new HashSet<>();
        for (WorkflowNode node : nodes) {
            if (!ids.add(node.nodeId())) {
                throw new IllegalStateException("duplicate node id: " + node.nodeId().value());
            }
        }
    }

    private void validateStartAndEndNodeCount() {
        long starts = nodes.stream().filter(node -> node.type() == NodeType.START).count();
        long ends = nodes.stream().filter(node -> node.type() == NodeType.END).count();
        if (starts != 1) {
            throw new IllegalStateException("workflow must contain exactly one start node");
        }
        if (ends != 1) {
            throw new IllegalStateException("workflow must contain exactly one end node");
        }
    }

    private void validateEdgesReferenceKnownNodes() {
        Set<NodeId> known = nodes.stream().map(WorkflowNode::nodeId).collect(Collectors.toSet());
        for (WorkflowEdge edge : edges) {
            if (!known.contains(edge.from()) || !known.contains(edge.to())) {
                throw new IllegalStateException("edges must reference known nodes");
            }
        }
    }

    private void validateCyclesOnlyThroughLoopNodes() {
        Map<NodeId, List<WorkflowEdge>> adjacency = edges.stream()
                .collect(Collectors.groupingBy(WorkflowEdge::from));
        Set<NodeId> visited = new HashSet<>();
        Set<NodeId> inPath = new HashSet<>();
        for (WorkflowNode node : nodes) {
            detectCycle(node.nodeId(), adjacency, visited, inPath, new ArrayDeque<>());
        }
    }

    private void detectCycle(NodeId current,
                             Map<NodeId, List<WorkflowEdge>> adjacency,
                             Set<NodeId> visited,
                             Set<NodeId> inPath,
                             Deque<NodeId> path) {
        if (inPath.contains(current)) {
            NodeId cycleSource = path.peekLast();
            WorkflowNode sourceNode = nodes.stream().filter(node -> node.nodeId().equals(cycleSource)).findFirst().orElseThrow();
            if (sourceNode.type() != NodeType.LOOP) {
                throw new IllegalStateException("cycles are only allowed through loop nodes");
            }
            return;
        }
        if (!visited.add(current)) {
            return;
        }
        inPath.add(current);
        path.addLast(current);
        for (WorkflowEdge next : adjacency.getOrDefault(current, List.of())) {
            detectCycle(next.to(), adjacency, visited, inPath, path);
        }
        path.removeLast();
        inPath.remove(current);
    }

    private WorkflowVersion findVersion(Version version) {
        return versions.stream()
                .filter(existing -> existing.version().equals(version))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("version not found: " + version));
    }

    private int findNodeIndex(NodeId nodeId) {
        for (int i = 0; i < nodes.size(); i++) {
            if (nodes.get(i).nodeId().equals(nodeId)) {
                return i;
            }
        }
        throw new IllegalStateException("node not found: " + nodeId.value());
    }

    private void assertNotDeleted() {
        if (deleted) {
            throw new IllegalStateException("workflow is deleted");
        }
    }

    private void replaceVersion(WorkflowVersion replacement) {
        for (int i = 0; i < versions.size(); i++) {
            if (versions.get(i).version().equals(replacement.version())) {
                versions.set(i, replacement);
                return;
            }
        }
        throw new IllegalStateException("version not found: " + replacement.version());
    }
}