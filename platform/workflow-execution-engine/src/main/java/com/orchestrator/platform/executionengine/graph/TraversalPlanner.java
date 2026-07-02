package com.orchestrator.platform.executionengine.graph;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.executionengine.condition.ConditionEvaluator;
import com.orchestrator.platform.executionengine.context.ExecutionContext;

public final class TraversalPlanner {

    private final ConditionEvaluator conditionEvaluator;

    public TraversalPlanner(ConditionEvaluator conditionEvaluator) {
        this.conditionEvaluator = conditionEvaluator;
    }

    public NodeId nextNode(WorkflowGraph graph, NodeId currentNode, ExecutionContext context) {
        for (WorkflowEdge edge : graph.outgoing(currentNode)) {
            if (edge.condition() == null || conditionEvaluator.evaluate(edge.condition(), context)) {
                return edge.to();
            }
        }
        return null;
    }
}