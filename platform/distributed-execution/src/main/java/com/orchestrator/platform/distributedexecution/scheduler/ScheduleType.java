package com.orchestrator.platform.distributedexecution.scheduler;

public enum ScheduleType {
    CRON,
    ONE_TIME,
    WEBHOOK,
    EVENT_DRIVEN,
    DEPENDENCY_TRIGGERED,
    DELAYED,
    RECURRING
}