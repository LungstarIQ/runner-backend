package com.runner.backend.listener;
import com.runner.backend.consumer.OperationMq;
import com.runner.backend.enums.OperationType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;
import java.util.Map;

/**
 * Fires only AFTER_COMMIT — i.e. only once the status change from
 * DbErrandService.transition() is durable. Turns the committed status into
 * one or more Map<String,Object> messages and hands each to OperationMq,
 * which fires OperationConsumer on its own thread.
 */
@Component
@RequiredArgsConstructor
public class ErrandStatusChangedListener {

    private final OperationMq operationMq;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onErrandStatusChanged(ErrandStatusChangedEvent event) {
        for (Map<String, Object> message : buildMessages(event)) {
            operationMq.processOperation(message);
        }
    }

    private List<Map<String, Object>> buildMessages(ErrandStatusChangedEvent event) {
        return switch (event.newStatus()) {
            case PROCESSING_PAYMENT -> List.of(
                    message(event, OperationType.PROCESS_PAYMENT),
                    message(event, OperationType.SEND_NOTIFICATION)
            );
            case COMPLETED -> List.of(
                    message(event, OperationType.COMPLETE_ERRAND),
                    message(event, OperationType.UPDATE_RUNNER_RATING),
                    message(event, OperationType.UPDATE_CUSTOMER_RATING),
                    message(event, OperationType.SEND_NOTIFICATION)
            );
            case CANCELLED -> List.of(
                    message(event, OperationType.CANCEL_ERRAND),
                    message(event, OperationType.SEND_NOTIFICATION)
            );
            default -> List.of();
        };
    }

    private Map<String, Object> message(ErrandStatusChangedEvent event, OperationType type) {
        return Map.of(
                "operationType", type,
                "errandId", event.errandId()
        );
    }
}

