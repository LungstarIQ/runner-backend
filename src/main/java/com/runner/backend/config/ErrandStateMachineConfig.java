package com.runner.backend.config;

import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.enums.ErrandStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.EnumMap;
import java.util.Map;

import static com.runner.backend.enums.ErrandEvent.*;
import static com.runner.backend.enums.ErrandStatus.*;

@Configuration
public class ErrandStateMachineConfig {

    @Bean
    public Map<ErrandStatus, Map<ErrandEvent, ErrandStatus>> errandTransitions() {
        Map<ErrandStatus, Map<ErrandEvent, ErrandStatus>> transitions = new EnumMap<>(ErrandStatus.class);

        put(transitions, POSTED, CLAIM, CLAIMED);
        put(transitions, POSTED, CANCEL, CANCELLED);

        put(transitions, CLAIMED, START_PICKUP, RUNNER_EN_ROUTE_TO_PICKUP);
        put(transitions, CLAIMED, CANCEL, CANCELLED);

        put(transitions, RUNNER_EN_ROUTE_TO_PICKUP, CONFIRM_PICKUP, PICKUP_CONFIRMED);
        put(transitions, RUNNER_EN_ROUTE_TO_PICKUP, CANCEL, DISPUTED);

        put(transitions, PICKUP_CONFIRMED, START_DELIVERY, RUNNER_EN_ROUTE_TO_DELIVERY);
        put(transitions, PICKUP_CONFIRMED, CANCEL, DISPUTED);

        put(transitions, RUNNER_EN_ROUTE_TO_DELIVERY, CONFIRM_DELIVERY, DELIVERED);
        put(transitions, RUNNER_EN_ROUTE_TO_DELIVERY, CANCEL, DISPUTED);

        put(transitions, DELIVERED, INITIATE_PAYMENT, AWAITING_PAYMENT);
        put(transitions, DELIVERED, DISPUTE, DISPUTED);

        put(transitions, AWAITING_PAYMENT, INITIATE_PAYMENT, PROCESSING_PAYMENT);

        put(transitions, PROCESSING_PAYMENT, PAYMENT_SUCCESS, COMPLETED);
        put(transitions, PROCESSING_PAYMENT, PAYMENT_FAILURE, PAYMENT_FAILED);

        put(transitions, PAYMENT_FAILED, RETRY_PAYMENT, PROCESSING_PAYMENT);
        put(transitions, PAYMENT_FAILED, DISPUTE, DISPUTED);

        return transitions;
    }

    private void put(Map<ErrandStatus, Map<ErrandEvent, ErrandStatus>> transitions,
                     ErrandStatus from, ErrandEvent event, ErrandStatus to) {
        transitions.computeIfAbsent(from, k -> new EnumMap<>(ErrandEvent.class)).put(event, to);
    }
}