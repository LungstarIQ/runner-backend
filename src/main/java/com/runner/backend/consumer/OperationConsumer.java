package com.runner.backend.consumer;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbUserService;
import com.runner.backend.enums.Event;
import com.runner.backend.enums.operation.OperationType;
import com.runner.backend.service.event.EventService;
import com.runner.backend.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Mirrors OperationConsumer from your reference project. One thing worth
 * flagging: the reference's switch only handles the operations it lists
 * and silently logs+drops anything else (the `default -> log.warn(...)`
 * branch) -- that's fine for a warning log, but it means a typo'd or
 * new-but-unwired OperationType fails silently at runtime with no error
 * surfaced to whoever queued the message. Same pattern kept here for
 * consistency, just flagging it as something to watch for as this grows
 * -- consider throwing here once this isn't just a prototype anymore.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OperationConsumer {

    private final DbErrandService dbErrandService;
    private final DbUserService dbUserService;
    private final EventService eventService;
    private final PaymentService paymentService;

    public void listen(Map<String, Object> message) {
        log.info("Received message: {}", message);
        OperationType operation = (OperationType) message.get("operation");

        switch (operation) {
            case CLAIM_ERRAND -> processClaim(message);
            case START_ERRAND -> processStart(message);
            case CONFIRM_DELIVERY -> processConfirmDelivery(message);
            case CONFIRM_PAYMENT -> processConfirmPayment(message);
            default -> log.warn("Unknown operation: {}", operation);
        }
    }

    private DbErrand loadErrand(Map<String, Object> message) {
        Long errandId = (Long) message.get("errandId");
        return dbErrandService.getErrandById(errandId);
    }

    private DbUser loadActor(Map<String, Object> message) {
        String actorFirebaseUid = (String) message.get("actorFirebaseUid");
        return dbUserService.getByFirebaseUid(actorFirebaseUid).orElseThrow();
    }

    public void processClaim(Map<String, Object> message) {
        DbErrand errand = loadErrand(message);
        DbUser actor = loadActor(message);
        errand.setRunner(actor);
        dbErrandService.saveErrand(errand);
        eventService.processEvent(Event.CLAIM, errand, actor);
    }

    public void processStart(Map<String, Object> message) {
        DbErrand errand = loadErrand(message);
        DbUser actor = loadActor(message);
        eventService.processEvent(Event.START_ERRAND, errand, actor);
    }

    public void processConfirmDelivery(Map<String, Object> message) {
        DbErrand errand = loadErrand(message);
        DbUser actor = loadActor(message);
        eventService.processEvent(Event.DELIVER, errand, actor);
    }

    public void processConfirmPayment(Map<String, Object> message) {
        DbErrand errand = loadErrand(message);
        paymentService.markPaid(errand.getErrandId());
        log.info("Payment confirmed for errand {}", errand.getErrandId());
    }
}
