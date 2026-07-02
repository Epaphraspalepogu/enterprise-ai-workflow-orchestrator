package com.orchestrator.platform.toolruntime.message;

public record StreamResponsePayload(String streamId) implements ResponsePayload {
    @Override
    public PayloadType type() {
        return PayloadType.STREAM;
    }
}