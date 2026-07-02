package com.orchestrator.platform.toolruntime.message;

public record StreamRequestPayload(String streamId) implements RequestPayload {
    @Override
    public PayloadType type() {
        return PayloadType.STREAM;
    }
}