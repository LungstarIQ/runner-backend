package com.runner.backend.controller;

import com.runner.backend.config.CurrentUserHolder;
import com.runner.backend.model.AppUser;
import com.runner.backend.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final CurrentUserHolder currentUserHolder;

    // Creates the DbUser row on first call for a given X-User-Id, just
    // returns it on every call after. For Postman: set X-User-Id to any
    // string (e.g. "test-poster-1") -- no real auth needed right now,
    // see DevUserFilter. When real auth comes back, this stays exactly
    // the same; only DevUserFilter's internals change.
    @PostMapping("/me")
    public AppUser me() {
        String uid = currentUserHolder.getFirebaseUid();
        // phone/email intentionally not populated here for now -- once
        // real auth is back, extend CurrentUserHolder to carry them off
        // the verified token and pass through here.
        return userService.getOrCreateByFirebaseUid(uid, null, null);
    }
}
