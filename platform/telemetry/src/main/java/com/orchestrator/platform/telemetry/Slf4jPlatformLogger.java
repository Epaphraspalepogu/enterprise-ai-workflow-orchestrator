package com.orchestrator.platform.telemetry;

import org.slf4j.Logger;

public final class Slf4jPlatformLogger implements PlatformLogger {

    private final Logger delegate;

    public Slf4jPlatformLogger(Logger delegate) {
        this.delegate = delegate;
    }

    @Override
    public void info(LogRecord record) {
        delegate.info(StructuredLogFormatter.format(record));
    }

    @Override
    public void warn(LogRecord record) {
        delegate.warn(StructuredLogFormatter.format(record));
    }

    @Override
    public void error(LogRecord record, Throwable throwable) {
        delegate.error(StructuredLogFormatter.format(record), throwable);
    }
}