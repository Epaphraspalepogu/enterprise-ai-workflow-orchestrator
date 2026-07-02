package com.orchestrator.platform.toolruntime.message;

public record AsyncResponsePayload(String operationId) implements ResponsePayload {
    @Override
    public PayloadType type() {
        return PayloadType.ASYNC;
    }
}