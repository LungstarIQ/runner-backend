package com.runner.backend.enums.operation;

/**
 * Mirrors your reference project's Operation enum (PAYMENT, COLLECT_PRODUCT,
 * PROCESS_ORDER) -- this is the "envelope" the async consumer dispatches
 * on, distinct from the FSM Event. One OperationType handler typically
 * fires one FSM Event via EventService once its own side effect (e.g.
 * actually confirming a SnapScan payment) has happened.
 */
public enum OperationType {
    CLAIM_ERRAND,
    START_ERRAND,
    CONFIRM_DELIVERY,
    CONFIRM_PAYMENT
}
