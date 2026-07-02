package com.orchestrator.platform.distributedexecution.messaging;

import java.time.Instant;

public record Envelope<T>(String messageId, Headers headers, T payload, Partition partition, Offset offset, Instant publishedAt) {
}