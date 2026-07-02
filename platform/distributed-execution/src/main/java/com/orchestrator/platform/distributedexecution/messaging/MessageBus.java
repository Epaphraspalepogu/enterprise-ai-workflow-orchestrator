package com.orchestrator.platform.distributedexecution.messaging;

public interface MessageBus {
    <T> Publisher<T> publisher(Topic topic, MessageSerializer<T> serializer);

    <T> Subscriber<T> subscriber(Queue queue, MessageDeserializer<T> deserializer, ConsumerGroup consumerGroup);
}