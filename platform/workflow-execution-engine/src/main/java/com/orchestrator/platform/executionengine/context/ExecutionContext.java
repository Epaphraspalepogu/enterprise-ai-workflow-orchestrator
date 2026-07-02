package com.orchestrator.platform.executionengine.context;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.executionengine.history.ExecutionHistoryEntry;
import com.orchestrator.platform.executionengine.history.ExecutionTimelineEntry;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class ExecutionContext {

    private final ExecutionMetadata metadata;
    private final Map<String, Object> variables;
    private final Map<String, Object> metadataValues;
    private final NodeId currentNode;
    private final Set<NodeId> visitedNodes;
    private final List<NodeId> executionPath;
    private final ExecutionStatistics statistics;
    private final List<ExecutionTimelineEntry> timeline;
    private final List<ExecutionHistoryEntry> history;
    private final Instant startedAt;

    private ExecutionContext(ExecutionMetadata metadata,
                             Map<String, Object> variables,
                             Map<String, Object> metadataValues,
                             NodeId currentNode,
                             Set<NodeId> visitedNodes,
                             List<NodeId> executionPath,
                             ExecutionStatistics statistics,
                             List<ExecutionTimelineEntry> timeline,
                             List<ExecutionHistoryEntry> history,
                             Instant startedAt) {
        this.metadata = metadata;
        this.variables = Map.copyOf(variables);
        this.metadataValues = Map.copyOf(metadataValues);
        this.currentNode = currentNode;
        this.visitedNodes = Set.copyOf(visitedNodes);
        this.executionPath = List.copyOf(executionPath);
        this.statistics = statistics;
        this.timeline = List.copyOf(timeline);
        this.history = List.copyOf(history);
        this.startedAt = startedAt;
    }

    public static ExecutionContext initialize(ExecutionMetadata metadata, Map<String, Object> variables, Instant startedAt) {
        return new ExecutionContext(metadata,
                variables,
                Map.of(),
                null,
                Set.of(),
                List.of(),
                ExecutionStatistics.initial(),
                List.of(),
                List.of(),
                startedAt);
    }

    public ExecutionMetadata metadata() {
        return metadata;
    }

    public Map<String, Object> variables() {
        return variables;
    }

    public Map<String, Object> metadataValues() {
        return metadataValues;
    }

    public Optional<NodeId> currentNode() {
        return Optional.ofNullable(currentNode);
    }

    public Set<NodeId> visitedNodes() {
        return visitedNodes;
    }

    public List<NodeId> executionPath() {
        return executionPath;
    }

    public ExecutionStatistics statistics() {
        return statistics;
    }

    public List<ExecutionTimelineEntry> timeline() {
        return timeline;
    }

    public List<ExecutionHistoryEntry> history() {
        return history;
    }

    public Instant startedAt() {
        return startedAt;
    }

    public ExecutionContext withCurrentNode(NodeId nodeId) {
        Set<NodeId> visited = new LinkedHashSet<>(visitedNodes);
        visited.add(nodeId);
        List<NodeId> path = new ArrayList<>(executionPath);
        path.add(nodeId);
        return new ExecutionContext(metadata, variables, metadataValues, nodeId, visited, path,
                statistics.incrementExecutedNodes(), timeline, history, startedAt);
    }

    public ExecutionContext withVariable(String key, Object value) {
        Map<String, Object> copy = new HashMap<>(variables);
        copy.put(key, value);
        return new ExecutionContext(metadata, copy, metadataValues, currentNode, visitedNodes, executionPath,
                statistics, timeline, history, startedAt);
    }

    public ExecutionContext withMetadataValue(String key, Object value) {
        Map<String, Object> copy = new HashMap<>(metadataValues);
        copy.put(key, value);
        return new ExecutionContext(metadata, variables, copy, currentNode, visitedNodes, executionPath,
                statistics, timeline, history, startedAt);
    }

    public ExecutionContext withHistoryEntry(ExecutionHistoryEntry entry) {
        List<ExecutionHistoryEntry> copy = new ArrayList<>(history);
        copy.add(entry);
        return new ExecutionContext(metadata, variables, metadataValues, currentNode, visitedNodes, executionPath,
                statistics, timeline, copy, startedAt);
    }

    public ExecutionContext withTimelineEntry(ExecutionTimelineEntry entry) {
        List<ExecutionTimelineEntry> copy = new ArrayList<>(timeline);
        copy.add(entry);
        return new ExecutionContext(metadata, variables, metadataValues, currentNode, visitedNodes, executionPath,
                statistics, copy, history, startedAt);
    }

    public ExecutionContext withRetryIncrement() {
        return new ExecutionContext(metadata, variables, metadataValues, currentNode, visitedNodes, executionPath,
                statistics.incrementRetries(), timeline, history, startedAt);
    }

    public ExecutionContext withFailureIncrement() {
        return new ExecutionContext(metadata, variables, metadataValues, currentNode, visitedNodes, executionPath,
                statistics.incrementFailures(), timeline, history, startedAt);
    }

    public ExecutionContext withWaitIncrement() {
        return new ExecutionContext(metadata, variables, metadataValues, currentNode, visitedNodes, executionPath,
                statistics.incrementWaits(), timeline, history, startedAt);
    }
}