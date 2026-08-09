package com.runner.backend.consumer;
import com.runner.backend.config.ErrandStateMachine;
import com.runner.backend.database.entity.DbBankAccount;
import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.service.DbBankAccountService;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbRunnerService;
import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.enums.OperationType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

/**
 * Runs on whatever thread OperationMq spawned it on — not the original
 * request thread, and not guaranteed to run in any transaction until a
 * @Transactional method below starts one. Retries happen entirely inside
 * listen() (a plain loop): since OperationMq's try/catch can't see
 * exceptions thrown on this separate thread, there's no other place for
 * retry/failure handling to live.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OperationConsumer {

    private static final int MAX_RETRIES = 3;

    private final DbErrandService dbErrandService;
    private final DbBankAccountService dbBankAccountService;
    private final DbRunnerService dbRunnerService;
    private final ErrandStateMachine stateMachine;

    public void listen(Map<String, Object> message) {
        OperationType type = (OperationType) message.get("operationType");
        UUID errandId = (UUID) message.get("errandId");

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                handle(type, errandId);
                return;
            } catch (Exception e) {
                log.warn("Operation {} for errand {} failed (attempt {}/{}): {}",
                        type, errandId, attempt, MAX_RETRIES, e.getMessage());
                if (attempt == MAX_RETRIES) {
                    // Retries exhausted — hand off to a human instead of
                    // losing the failure silently in the logs.
                    dbErrandService.transition(errandId, ErrandEvent.DISPUTE, stateMachine);
                }
            }
        }
    }

    private void handle(OperationType type, UUID errandId) {
        switch (type) {
            case PROCESS_PAYMENT -> handleProcessPayment(errandId);
            case RELEASE_PAYMENT -> handleReleasePayment(errandId);
            case SEND_NOTIFICATION -> handleSendNotification(errandId);
            case UPDATE_RUNNER_RATING -> handleUpdateRunnerRating(errandId);
            case UPDATE_CUSTOMER_RATING -> handleUpdateCustomerRating(errandId);
            case COMPLETE_ERRAND -> handleCompleteErrand(errandId);
            case CANCEL_ERRAND -> handleCancelErrand(errandId);
            case REFUND_PAYMENT -> handleRefundPayment(errandId);
        }
    }

    private void handleProcessPayment(UUID errandId) {
        DbErrand errand = dbErrandService.findById(errandId);
        DbBankAccount customerAccount = errand.getCustomer().getBankAccount();
        DbBankAccount runnerAccount = errand.getRunner().getBankAccount();
        dbBankAccountService.transferForErrand(customerAccount, runnerAccount, errand.getPayoutAmount(), errand);
        dbErrandService.transition(errand.getId(), ErrandEvent.PAYMENT_SUCCESS, stateMachine);
    }

    private void handleReleasePayment(UUID errandId) {
        log.info("[release-payment] no-op — payment already transferred at PROCESS_PAYMENT for errand {}", errandId);
    }

    private void handleSendNotification(UUID errandId) {
        log.info("[notify] errand {}", errandId);
    }

    private void handleUpdateRunnerRating(UUID errandId) {
        DbErrand errand = dbErrandService.findById(errandId);
        if (errand.getRunner() != null) {
            dbRunnerService.recomputeRating(errand.getRunner().getId());
        }
    }

    private void handleUpdateCustomerRating(UUID errandId) {
        log.debug("[customer-rating] no-op — Customer has no rating field yet");
    }

    private void handleCompleteErrand(UUID errandId) {
        log.info("[complete] errand {} finalized", errandId);
    }

    private void handleCancelErrand(UUID errandId) {
        log.info("[cancel] errand {} cancelled, no funds held to release", errandId);
    }

    private void handleRefundPayment(UUID errandId) {
        DbErrand errand = dbErrandService.findById(errandId);
        DbBankAccount runnerAccount = errand.getRunner().getBankAccount();
        DbBankAccount customerAccount = errand.getCustomer().getBankAccount();
        dbBankAccountService.refund(runnerAccount, customerAccount, errand.getPayoutAmount(), errand);
    }
}