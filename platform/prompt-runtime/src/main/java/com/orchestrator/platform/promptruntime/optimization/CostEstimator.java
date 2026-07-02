package com.orchestrator.platform.promptruntime.optimization;

public interface CostEstimator {
    double estimate(String renderedPrompt);
}