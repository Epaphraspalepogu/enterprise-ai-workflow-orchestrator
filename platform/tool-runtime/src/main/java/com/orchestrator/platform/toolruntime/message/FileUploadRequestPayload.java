package com.orchestrator.platform.toolruntime.message;

public record FileUploadRequestPayload(String fileName, byte[] content) implements RequestPayload {
    @Override
    public PayloadType type() {
        return PayloadType.FILE_UPLOAD;
    }
}