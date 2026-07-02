package com.orchestrator.platform.toolruntime.message;

public record FileDownloadResponsePayload(String fileName, byte[] content) implements ResponsePayload {
    @Override
    public PayloadType type() {
        return PayloadType.FILE_DOWNLOAD;
    }
}