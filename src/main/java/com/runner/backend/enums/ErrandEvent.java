package com.runner.backend.enums;

public enum ErrandEvent {
    CLAIM,
    START_PICKUP,
    CONFIRM_PICKUP,
    START_DELIVERY,
    CONFIRM_DELIVERY,
    INITIATE_PAYMENT,
    PAYMENT_SUCCESS,
    PAYMENT_FAILURE,
    RETRY_PAYMENT,
    COMPLETE,
    CANCEL,
    DISPUTE
}
