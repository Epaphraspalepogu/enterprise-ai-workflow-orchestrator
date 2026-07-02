package com.orchestrator.platform.promptruntime.optimization;

public interface TokenEstimator {
    long estimate(String renderedPrompt);
}