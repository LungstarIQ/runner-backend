package com.runner.backend.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Same simulated-queue approach as your reference OperationMq: fire the
 * consumer on a raw new Thread rather than going through a real broker.
 *
 * Worth being aware of two things this glosses over, same as in the
 * original:
 *   1. No thread pool -- a burst of claims/deliveries spawns one raw
 *      thread each, unbounded.
 *   2. The try/catch around thread.start() can't actually catch
 *      exceptions thrown inside the thread's run() body (they happen on
 *      a different call stack) -- so a failure in operationConsumer.listen
 *      is only ever visible as an uncaught exception in the logs, not as
 *      an error surfaced to whoever called processOperation.
 *
 * Both are fine for local dev / a single-instance MVP. When you're ready
 * to run more than one backend instance, this is the seam to replace with
 * a real broker (RabbitMQ slots into the existing docker-compose easily)
 * plus a bounded @Async executor instead of raw Thread.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class OperationMq {

    private final OperationConsumer operationConsumer;

    public void processOperation(Map<String, Object> message) {
        try {
            Thread thread = new Thread(() -> operationConsumer.listen(message));
            thread.start();
        } catch (Exception e) {
            log.error("processOperation Exception => {}", e.getMessage());
        }
    }
}
