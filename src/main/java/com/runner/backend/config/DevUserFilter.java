package com.runner.backend.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Stand-in for FirebaseTokenFilter while auth is deferred. Reads
 * "X-User-Id" straight off the request with no verification at all --
 * whatever string you put there becomes the "firebaseUid" that
 * POST /api/users/me will create-or-fetch a DbUser row for.
 *
 * In Postman: just set a header X-User-Id: test-poster-1 (or
 * test-runner-1, etc.) per request to act as a different test user.
 * No token, no Firebase project setup needed to exercise any endpoint.
 *
 * Swapping real auth back in later is a one-file change: replace this
 * class's body with FirebaseTokenFilter's (verify the Bearer token,
 * call currentUserHolder.setFirebaseUid(decoded.getUid()) same as here)
 * -- nothing in the controllers/services needs to change, they only
 * ever talk to CurrentUserHolder, never to this filter directly.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DevUserFilter extends OncePerRequestFilter {

    private final CurrentUserHolder currentUserHolder;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String userId = request.getHeader("X-User-Id");
        if (userId == null || userId.isBlank()) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing X-User-Id header (auth is deferred -- see DevUserFilter)");
            return;
        }

        currentUserHolder.setFirebaseUid(userId);
        chain.doFilter(request, response);
    }
}
