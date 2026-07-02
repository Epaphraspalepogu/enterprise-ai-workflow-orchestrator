package com.orchestrator.platform.executionengine.state;

public record ExecutionTransition(ExecutionEngineState from, ExecutionEngineState to) {
}