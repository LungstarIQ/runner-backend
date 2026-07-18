package com.runner.backend.util;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
public class FsmUtils {


    private static final JsonMapper mapper = JsonMapper.builder().build();

    public static <T> T readValue(String value, Class<T> valueType) {
        try {
            return mapper.readValue(value, valueType);
        } catch (Exception e) {
            log.error("Error parsing value: {}", e.getMessage());
            return null;
        }
    }

    public static <T> String writeValue(T value) {
        try {
            return mapper.writeValueAsString(value);
        } catch (Exception e) {
            log.error("Error converting object to JSON: {}", e.getMessage());
            return null;
        }
    }
}