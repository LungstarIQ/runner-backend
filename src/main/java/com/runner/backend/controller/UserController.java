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

    @PostMapping("/me")
    public AppUser me() {
        String uid = currentUserHolder.getFirebaseUid();
        // phone/email intentionally not populated here for now -- once
        // real auth is back, extend CurrentUserHolder to carry them off
        // the verified token and pass through here.
        return userService.getOrCreateByFirebaseUid(uid, null, null);
    }
}
