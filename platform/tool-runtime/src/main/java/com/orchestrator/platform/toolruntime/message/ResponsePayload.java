package com.orchestrator.platform.toolruntime.message;

public sealed interface ResponsePayload permits JsonResponsePayload, BinaryResponsePayload, StreamResponsePayload, AsyncResponsePayload, PaginatedResponsePayload, FileDownloadResponsePayload {
    PayloadType type();
}