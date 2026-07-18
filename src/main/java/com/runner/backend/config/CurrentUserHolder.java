package com.runner.backend.config;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

/**
 * Request-scoped holder for "who is calling" -- set once per request by
 * whichever filter is active (DevUserFilter for now, FirebaseTokenFilter
 * later once real auth is back in), read by controllers/services that
 * need the caller's identity. Nothing outside config/ should care which
 * filter set it.
 */
@Component
@RequestScope
public class CurrentUserHolder {
    private String firebaseUid;

    public String getFirebaseUid() {
        return firebaseUid;
    }

    public void setFirebaseUid(String firebaseUid) {
        this.firebaseUid = firebaseUid;
    }
}
