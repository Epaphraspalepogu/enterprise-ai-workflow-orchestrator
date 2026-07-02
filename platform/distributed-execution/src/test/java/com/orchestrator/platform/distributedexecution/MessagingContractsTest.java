package com.orchestrator.platform.distributedexecution;

import com.orchestrator.platform.distributedexecution.messaging.*;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MessagingContractsTest {

    @Test
    void shouldCoverMessagingContractsAndRetryDeadLetter() {
        AtomicBoolean handlerCalled = new AtomicBoolean(false);
        MessageSerializer<String> serializer = payload -> payload.getBytes(StandardCharsets.UTF_8);
        MessageDeserializer<String> deserializer = bytes -> new String(bytes, StandardCharsets.UTF_8);
        DeadLetterQueue deadLetterQueue = (envelope, reason) -> { };
        RetryQueue retryQueue = (envelope, delay, attempt) -> { };

        Publisher<String> publisher = envelope -> { };
        Subscriber<String> subscriber = new Subscriber<>() {
            @Override
            public void onMessage(java.util.function.Consumer<Envelope<String>> handler) {
                handler.accept(new Envelope<>("msg-1", new Headers(java.util.Map.of()), "payload", new Partition(0), new Offset(1), Instant.now()));
            }

            @Override
            public void acknowledge(Offset offset) {
            }

            @Override
            public void negativeAcknowledge(Offset offset, String reason) {
            }
        };

        publisher.publish(new Envelope<>("m1", new Headers(java.util.Map.of("k", "v")), "payload", new Partition(0), new Offset(0), Instant.now()));
        subscriber.onMessage(message -> handlerCalled.set("payload".equals(message.payload())));
        deadLetterQueue.send(new Envelope<>("m2", new Headers(java.util.Map.of()), serializer.serialize("bad"), new Partition(1), new Offset(5), Instant.now()), "decode failed");
        retryQueue.scheduleRetry(new Envelope<>("m3", new Headers(java.util.Map.of()), serializer.serialize("retry"), new Partition(1), new Offset(6), Instant.now()), Duration.ofSeconds(5), 2);

        assertTrue(handlerCalled.get());
        assertTrue(deserializer.deserialize(serializer.serialize("ok")).equals("ok"));
    }
}