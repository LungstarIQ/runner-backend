package com.runner.backend.exception;

import java.util.UUID;

public class ErrandAlreadyClaimedException extends RuntimeException {
    public ErrandAlreadyClaimedException(UUID errandId) {
        super("Errand already claimed by another runner: " + errandId);
    }
}
