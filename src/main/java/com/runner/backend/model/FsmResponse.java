package com.runner.backend.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Mirrors your reference FsmResponse -- errors as a list of strings (kept
 * loose deliberately, this is a debug-facing shape, not client-facing API
 * you'd version) plus whatever data the endpoint wants to return.
 */
@Getter
@Setter
public class FsmResponse<T> {
    private List<String> errors;
    private T data;
}
