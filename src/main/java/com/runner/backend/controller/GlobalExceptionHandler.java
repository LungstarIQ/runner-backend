package com.runner.backend.controller;

import com.runner.backend.model.FsmResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

// Mirrors the shape of your reference FsmResponse (errors + data), so an
// invalid transition comes back as a clean 400 with a real message
// instead of a raw 500 stack trace.
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({IllegalStateException.class, IllegalArgumentException.class})
    public ResponseEntity<FsmResponse<Object>> handleBadRequest(RuntimeException e) {
        FsmResponse<Object> response = new FsmResponse<>();
        response.setErrors(List.of(e.getMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
