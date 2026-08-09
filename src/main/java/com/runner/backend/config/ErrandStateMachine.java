package com.runner.backend.config;

import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.enums.ErrandStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ErrandStateMachine {

    private final Map<ErrandStatus, Map<ErrandEvent, ErrandStatus>> errandTransitions;

    public ErrandStatus apply(ErrandStatus current, ErrandEvent event) {
        Map<ErrandEvent, ErrandStatus> legal = errandTransitions.get(current);
        if (legal == null || !legal.containsKey(event)) {
            throw new IllegalStateException("Event " + event + " is not valid from status " + current);
        }
        return legal.get(event);
    }
}
