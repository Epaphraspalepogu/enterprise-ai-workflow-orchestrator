package com.orchestrator.platform.toolruntime.message;

public record BinaryRequestPayload(byte[] bytes) implements RequestPayload {
    @Override
    public PayloadType type() {
        return PayloadType.BINARY;
    }
}