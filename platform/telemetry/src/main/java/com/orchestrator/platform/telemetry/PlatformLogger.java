package com.orchestrator.platform.telemetry;

public interface PlatformLogger {
    void info(LogRecord record);

    void warn(LogRecord record);

    void error(LogRecord record, Throwable throwable);
}