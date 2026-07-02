package com.orchestrator.platform.executionengine.service;

import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.distributedexecution.coordinator.CoordinatorPolicy;
import com.orchestrator.platform.distributedexecution.coordinator.DefaultExecutionCoordinator;
import com.orchestrator.platform.distributedexecution.coordinator.ExecutionAssignment;
import com.orchestrator.platform.distributedexecution.coordinator.ExecutionCoordinator;
import com.orchestrator.platform.distributedexecution.coordinator.ExecutionPlan;
import com.orchestrator.platform.distributedexecution.coordinator.NoOpWorkflowDispatcher;
import com.orchestrator.platform.distributedexecution.coordinator.SimpleExecutionBalancer;
import com.orchestrator.platform.distributedexecution.coordinator.SimpleExecutionPartitioner;
import com.orchestrator.platform.distributedexecution.coordinator.SimpleExecutionPlanner;
import com.orchestrator.platform.distributedexecution.coordinator.SimpleExecutionRouter;
import com.orchestrator.platform.distributedexecution.coordinator.WorkflowDispatcher;
import com.orchestrator.platform.executionengine.checkpoint.CheckpointManager;
import com.orchestrator.platform.executionengine.condition.ConditionEvaluator;
import com.orchestrator.platform.executionengine.context.ContextManager;
import com.orchestrator.platform.executionengine.context.ExecutionContext;
import com.orchestrator.platform.executionengine.context.ExecutionMetadata;
import com.orchestrator.platform.executionengine.event.CheckpointCreated;
import com.orchestrator.platform.executionengine.event.ExecutionCancelled;
import com.orchestrator.platform.executionengine.event.ExecutionCompleted;
import com.orchestrator.platform.executionengine.event.ExecutionEngineEvent;
import com.orchestrator.platform.executionengine.event.ExecutionPaused;
import com.orchestrator.platform.executionengine.event.ExecutionRetried;
import com.orchestrator.platform.executionengine.event.ExecutionStarted;
import com.orchestrator.platform.executionengine.event.ExecutionTimedOut;
import com.orchestrator.platform.executionengine.event.NodeCompleted;
import com.orchestrator.platform.executionengine.event.NodeFailed;
import com.orchestrator.platform.executionengine.event.NodeStarted;
import com.orchestrator.platform.executionengine.graph.TraversalPlanner;
import com.orchestrator.platform.executionengine.graph.WorkflowGraph;
import com.orchestrator.platform.executionengine.graph.WorkflowGraphBuilder;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionResult;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutionStatus;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutor;
import com.orchestrator.platform.executionengine.interpreter.NodeExecutorRegistry;
import com.orchestrator.platform.executionengine.observer.ExecutionListener;
import com.orchestrator.platform.executionengine.observer.ExecutionObserver;
import com.orchestrator.platform.executionengine.pipeline.ExecutionPipeline;
import com.orchestrator.platform.executionengine.policy.EngineExecutionPolicy;
import com.orchestrator.platform.executionengine.retry.RetryContext;
import com.orchestrator.platform.executionengine.retry.RetryCoordinator;
import com.orchestrator.platform.executionengine.retry.RetryDecisionType;
import com.orchestrator.platform.executionengine.retry.RetryResult;
import com.orchestrator.platform.executionengine.state.ExecutionEngineState;
import com.orchestrator.platform.executionengine.state.ExecutionLifecycleManager;
import com.orchestrator.platform.executionengine.state.ExecutionStateMachine;
import com.orchestrator.platform.executionengine.timeout.ExecutionTimeoutContext;
import com.orchestrator.platform.executionengine.timeout.TimeoutDecision;
import com.orchestrator.platform.executionengine.timeout.TimeoutDecisionType;
import com.orchestrator.platform.executionengine.timeout.TimeoutManager;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class WorkflowExecutionEngine {

    private final ContextManager contextManager;
    private final WorkflowGraphBuilder graphBuilder;
    private final TraversalPlanner traversalPlanner;
    private final NodeExecutorRegistry executorRegistry;
    private final ExecutionPipeline pipeline;
    private final RetryCoordinator retryCoordinator;
    private final TimeoutManager timeoutManager;
    private final CheckpointManager checkpointManager;
    private final List<ExecutionObserver> observers;
    private final List<ExecutionListener> listeners;
    private final ExecutionCoordinator executionCoordinator;
    private final WorkflowDispatcher workflowDispatcher;

    public WorkflowExecutionEngine(ContextManager contextManager,
                                   ConditionEvaluator conditionEvaluator,
                                   List<NodeExecutor> executors,
                                   ExecutionPipeline pipeline,
                                   RetryCoordinator retryCoordinator,
                                   TimeoutManager timeoutManager,
                                   CheckpointManager checkpointManager,
                                   List<ExecutionObserver> observers,
                                   List<ExecutionListener> listeners) {
                    this(contextManager,
                        conditionEvaluator,
                        executors,
                        pipeline,
                        retryCoordinator,
                        timeoutManager,
                        checkpointManager,
                        observers,
                        listeners,
                        new DefaultExecutionCoordinator(
                            new SimpleExecutionPlanner(),
                            new SimpleExecutionPartitioner(),
                            new SimpleExecutionRouter(),
                            new SimpleExecutionBalancer()),
                        new NoOpWorkflowDispatcher());
                    }

                    public WorkflowExecutionEngine(ContextManager contextManager,
                                   ConditionEvaluator conditionEvaluator,
                                   List<NodeExecutor> executors,
                                   ExecutionPipeline pipeline,
                                   RetryCoordinator retryCoordinator,
                                   TimeoutManager timeoutManager,
                                   CheckpointManager checkpointManager,
                                   List<ExecutionObserver> observers,
                                   List<ExecutionListener> listeners,
                                   ExecutionCoordinator executionCoordinator,
                                   WorkflowDispatcher workflowDispatcher) {
        this.contextManager = Objects.requireNonNull(contextManager, "contextManager");
        this.graphBuilder = new WorkflowGraphBuilder();
        this.traversalPlanner = new TraversalPlanner(conditionEvaluator);
        this.executorRegistry = new NodeExecutorRegistry(executors);
        this.pipeline = Objects.requireNonNull(pipeline, "pipeline");
        this.retryCoordinator = Objects.requireNonNull(retryCoordinator, "retryCoordinator");
        this.timeoutManager = Objects.requireNonNull(timeoutManager, "timeoutManager");
        this.checkpointManager = Objects.requireNonNull(checkpointManager, "checkpointManager");
        this.observers = List.copyOf(observers);
        this.listeners = List.copyOf(listeners);
        this.executionCoordinator = Objects.requireNonNull(executionCoordinator, "executionCoordinator");
        this.workflowDispatcher = Objects.requireNonNull(workflowDispatcher, "workflowDispatcher");
    }

    public WorkflowExecutionResult execute(WorkflowVersion version,
                                           ExecutionMetadata metadata,
                                           Map<String, Object> variables,
                                           EngineExecutionPolicy policy) {
        WorkflowGraph graph = graphBuilder.build(version);
        ExecutionContext context = contextManager.initialize(metadata, variables, Instant.now());
        ExecutionLifecycleManager lifecycle = new ExecutionLifecycleManager(new ExecutionStateMachine());

        moveTo(lifecycle, ExecutionEngineState.VALIDATING);
        moveTo(lifecycle, ExecutionEngineState.READY);
        moveTo(lifecycle, ExecutionEngineState.RUNNING);
        emit(new ExecutionStarted(metadata.executionId().value(), Instant.now()));

        ExecutionPlan executionPlan = executionCoordinator.plan(
            metadata.executionId(),
            version,
            variables,
            new CoordinatorPolicy(policy.timeoutPolicy().executionTimeout(), Math.max(1, policy.maxSteps()), Math.max(1, version.nodes().size()))
        );

        RetryContext retryContext = new RetryContext(0, List.of(), null);
        WorkflowNode current = graph.startNode();
        int steps = 0;

        while (current != null) {
            steps++;
            if (steps > policy.maxSteps()) {
                moveTo(lifecycle, ExecutionEngineState.CANCELLED);
                emit(new ExecutionCancelled(metadata.executionId().value(), Instant.now()));
                return new WorkflowExecutionResult(lifecycle.currentState(), context, "execution exceeded max steps");
            }

            context = context.withCurrentNode(current.nodeId());
            emit(new NodeStarted(metadata.executionId().value(), current.nodeId().value(), Instant.now()));

                NodeId executingNodeId = current.nodeId();
                NodeType executingNodeType = current.type();

                executionPlan.items().stream()
                    .filter(planItem -> planItem.nodeId().equals(executingNodeId))
                    .findFirst()
                    .ifPresent(planItem -> {
                    ExecutionAssignment assignment = executionCoordinator.assign(executionPlan, planItem);
                    workflowDispatcher.dispatch(new com.orchestrator.platform.distributedexecution.coordinator.ExecutionDispatchRequest(
                        assignment.executionId(),
                        assignment.nodeId(),
                        assignment.workerId(),
                        Map.of("nodeType", executingNodeType.name())
                    ));
                    executionCoordinator.heartbeat(new com.orchestrator.platform.distributedexecution.coordinator.ExecutionHeartbeat(
                        assignment.executionId(),
                        assignment.workerId(),
                        Instant.now(),
                        Map.of("node", assignment.nodeId().value())
                    ));
                    });

            TimeoutDecision timeout = timeoutManager.evaluate(
                    policy.timeoutPolicy(),
                    new ExecutionTimeoutContext(context.startedAt(), Instant.now(), Instant.now()));
            if (timeout.decisionType() != TimeoutDecisionType.CONTINUE) {
                moveTo(lifecycle, ExecutionEngineState.TIMED_OUT);
                emit(new ExecutionTimedOut(metadata.executionId().value(), timeout.reason(), Instant.now()));
                return new WorkflowExecutionResult(lifecycle.currentState(), context, timeout.reason());
            }

            NodeExecutor executor = executorRegistry.resolve(current);
            NodeExecutionResult result = pipeline.execute(current, context,
                    (node, effectiveContext) -> executor.execute(node, effectiveContext)).result();

            for (Map.Entry<String, Object> output : result.outputVariables().entrySet()) {
                context = context.withVariable(output.getKey(), output.getValue());
            }

            if (result.status() == NodeExecutionStatus.FAILED) {
                context = context.withFailureIncrement();
                RetryResult retryResult = retryCoordinator.evaluate(policy.retryPolicy(), retryContext);
                retryContext = retryResult.context();
                if (retryResult.decision().decisionType() == RetryDecisionType.RETRY) {
                    moveTo(lifecycle, ExecutionEngineState.RETRYING);
                    emit(new ExecutionRetried(metadata.executionId().value(), current.nodeId().value(), retryContext.attempt(), Instant.now()));
                    moveTo(lifecycle, ExecutionEngineState.RUNNING);
                    context = context.withRetryIncrement();
                    continue;
                }

                moveTo(lifecycle, ExecutionEngineState.FAILED);
                emit(new NodeFailed(metadata.executionId().value(), current.nodeId().value(), result.message(), Instant.now()));
                return new WorkflowExecutionResult(lifecycle.currentState(), context, result.message());
            }

            if (result.status() == NodeExecutionStatus.WAITING) {
                moveTo(lifecycle, ExecutionEngineState.WAITING);
                moveTo(lifecycle, ExecutionEngineState.PAUSED);
                emit(new ExecutionPaused(metadata.executionId().value(), Instant.now()));
                return new WorkflowExecutionResult(lifecycle.currentState(), context.withWaitIncrement(), result.message());
            }

            emit(new NodeCompleted(metadata.executionId().value(), current.nodeId().value(), Instant.now()));
            var checkpoint = checkpointManager.createCheckpoint(metadata.executionId().value(), context);
            emit(new CheckpointCreated(metadata.executionId().value(), checkpoint.checkpointId(), Instant.now()));

            if (current.type() == NodeType.END) {
                break;
            }

            NodeId nextNodeId = traversalPlanner.nextNode(graph, current.nodeId(), context);
            if (nextNodeId == null) {
                break;
            }
            current = graph.node(nextNodeId);
        }

        moveTo(lifecycle, ExecutionEngineState.COMPLETED);
        emit(new ExecutionCompleted(metadata.executionId().value(), Instant.now()));
        return new WorkflowExecutionResult(lifecycle.currentState(), contextManager.snapshot(context), "execution completed");
    }

    private void moveTo(ExecutionLifecycleManager lifecycle, ExecutionEngineState target) {
        ExecutionEngineState from = lifecycle.currentState();
        lifecycle.moveTo(target);
        listeners.forEach(listener -> listener.onStateChanged(from, target));
    }

    private void emit(ExecutionEngineEvent event) {
        for (ExecutionObserver observer : new ArrayList<>(observers)) {
            observer.onEvent(event);
        }
    }
}