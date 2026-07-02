package com.orchestrator.platform.events;

public record EventEnvelope<T>(EventMetadata metadata, T payload) {
}