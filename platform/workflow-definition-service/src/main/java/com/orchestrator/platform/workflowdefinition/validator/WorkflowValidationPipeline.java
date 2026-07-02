package com.orchestrator.platform.workflowdefinition.validator;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowVariable;
import com.orchestrator.platform.workflowdefinition.dto.ValidationIssue;
import com.orchestrator.platform.workflowdefinition.dto.ValidationIssueType;
import com.orchestrator.platform.workflowdefinition.dto.ValidationReportDto;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class WorkflowValidationPipeline {

    public ValidationReportDto validate(WorkflowAggregate aggregate) {
        List<ValidationIssue> issues = new ArrayList<>();
        collectStartEndIssues(aggregate, issues);
        collectDuplicateNodeIssues(aggregate, issues);
        collectBrokenReferences(aggregate, issues);
        collectDisconnectedIssues(aggregate, issues);
        collectCycleIssues(aggregate, issues);
        collectInvalidExpressionIssues(aggregate, issues);
        collectVariableIssues(aggregate, issues);
        collectConfigIssues(aggregate, issues);
        return new ValidationReportDto(issues.isEmpty(), issues);
    }

    private void collectStartEndIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        long startCount = aggregate.nodes().stream().filter(node -> node.type() == NodeType.START).count();
        long endCount = aggregate.nodes().stream().filter(node -> node.type() == NodeType.END).count();
        if (startCount != 1) {
            issues.add(new ValidationIssue(ValidationIssueType.MISSING_START_NODE, "WF-START", "Workflow must contain exactly one start node", "nodes"));
        }
        if (endCount != 1) {
            issues.add(new ValidationIssue(ValidationIssueType.MISSING_END_NODE, "WF-END", "Workflow must contain exactly one end node", "nodes"));
        }
    }

    private void collectDuplicateNodeIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        Set<NodeId> unique = new HashSet<>();
        for (WorkflowNode node : aggregate.nodes()) {
            if (!unique.add(node.nodeId())) {
                issues.add(new ValidationIssue(ValidationIssueType.DUPLICATE_IDS, "WF-DUP", "Duplicate node id: " + node.nodeId().value(), "nodes"));
            }
        }
    }

    private void collectBrokenReferences(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        Set<NodeId> existing = aggregate.nodes().stream().map(WorkflowNode::nodeId).collect(java.util.stream.Collectors.toSet());
        for (WorkflowEdge edge : aggregate.edges()) {
            if (!existing.contains(edge.from()) || !existing.contains(edge.to())) {
                issues.add(new ValidationIssue(ValidationIssueType.BROKEN_REFERENCES, "WF-REF", "Edge references unknown node", "edges"));
            }
        }
    }

    private void collectDisconnectedIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        WorkflowNode start = aggregate.nodes().stream().filter(node -> node.type() == NodeType.START).findFirst().orElse(null);
        if (start == null) {
            return;
        }
        Map<NodeId, List<NodeId>> graph = new HashMap<>();
        for (WorkflowEdge edge : aggregate.edges()) {
            graph.computeIfAbsent(edge.from(), ignored -> new ArrayList<>()).add(edge.to());
        }
        Set<NodeId> visited = new HashSet<>();
        ArrayDeque<NodeId> queue = new ArrayDeque<>();
        queue.add(start.nodeId());
        while (!queue.isEmpty()) {
            NodeId current = queue.poll();
            if (!visited.add(current)) {
                continue;
            }
            for (NodeId next : graph.getOrDefault(current, List.of())) {
                queue.add(next);
            }
        }
        for (WorkflowNode node : aggregate.nodes()) {
            if (!visited.contains(node.nodeId())) {
                issues.add(new ValidationIssue(ValidationIssueType.DISCONNECTED_NODES, "WF-DISCON", "Node is disconnected: " + node.nodeId().value(), "nodes"));
            }
        }
    }

    private void collectCycleIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        try {
            aggregate.validate();
        } catch (IllegalStateException exception) {
            if (exception.getMessage() != null && exception.getMessage().contains("cycles")) {
                issues.add(new ValidationIssue(ValidationIssueType.CYCLES, "WF-CYCLE", exception.getMessage(), "edges"));
            }
        }
    }

    private void collectInvalidExpressionIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        for (WorkflowEdge edge : aggregate.edges()) {
            if (edge.condition() == null || edge.condition().value().isBlank()) {
                issues.add(new ValidationIssue(ValidationIssueType.INVALID_EXPRESSIONS, "WF-EXPR", "Edge condition expression is missing", "edges"));
            }
        }
    }

    private void collectVariableIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        for (WorkflowVariable variable : aggregate.variables().values()) {
            if (variable.schema() == null) {
                issues.add(new ValidationIssue(ValidationIssueType.VARIABLE_VALIDATION, "WF-VAR", "Variable schema is missing for " + variable.name(), "variables"));
            }
        }
    }

    private void collectConfigIssues(WorkflowAggregate aggregate, List<ValidationIssue> issues) {
        for (WorkflowNode node : aggregate.nodes()) {
            if (node.configuration() == null) {
                issues.add(new ValidationIssue(ValidationIssueType.CONFIGURATION_VALIDATION, "WF-CONFIG", "Node configuration missing: " + node.nodeId().value(), "nodes"));
            }
        }
    }
}