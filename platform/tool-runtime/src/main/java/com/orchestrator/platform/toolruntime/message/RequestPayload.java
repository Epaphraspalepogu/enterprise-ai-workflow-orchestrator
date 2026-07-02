package com.orchestrator.platform.toolruntime.message;

public sealed interface RequestPayload permits JsonRequestPayload, BinaryRequestPayload, StreamRequestPayload, FileUploadRequestPayload {
    PayloadType type();
}