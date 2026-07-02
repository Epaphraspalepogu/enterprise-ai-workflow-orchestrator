package com.orchestrator.platform.distributedexecution.worker;

public record WorkerStatistics(int runningTasks, int queuedTasks, double utilization, long completedTasks, long failedTasks) {
}