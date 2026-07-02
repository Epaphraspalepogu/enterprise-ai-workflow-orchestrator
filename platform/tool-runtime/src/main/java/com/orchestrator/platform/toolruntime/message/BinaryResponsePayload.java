package com.orchestrator.platform.toolruntime.message;

public record BinaryResponsePayload(byte[] bytes) implements ResponsePayload {
    @Override
    public PayloadType type() {
        return PayloadType.BINARY;
    }
}