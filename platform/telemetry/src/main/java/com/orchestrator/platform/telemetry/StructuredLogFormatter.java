package com.orchestrator.platform.telemetry;

import java.util.Map;
import java.util.StringJoiner;

public final class StructuredLogFormatter {

    private StructuredLogFormatter() {
    }

    public static String format(LogRecord record) {
        StringJoiner joiner = new StringJoiner(" ");
        joiner.add("message=\"" + sanitize(record.message()) + "\"");
        joiner.add("tenant_id=\"" + sanitize(record.tenantId()) + "\"");
        joiner.add("correlation_id=\"" + sanitize(record.correlationId()) + "\"");
        joiner.add("trace_id=\"" + sanitize(record.traceId()) + "\"");
        joiner.add("resource_id=\"" + sanitize(record.resourceId()) + "\"");
        joiner.add("context=\"" + formatContext(record.context()) + "\"");
        return joiner.toString();
    }

    private static String formatContext(Map<String, Object> context) {
        if (context == null || context.isEmpty()) {
            return "{}";
        }
        return context.entrySet().stream()
                .map(entry -> entry.getKey() + ":" + sanitize(String.valueOf(entry.getValue())))
                .reduce((left, right) -> left + "," + right)
                .map(value -> "{" + value + "}")
                .orElse("{}");
    }

    private static String sanitize(String value) {
        if (value == null) {
            return "";
        }
        return value.replace('"', '_');
    }
}