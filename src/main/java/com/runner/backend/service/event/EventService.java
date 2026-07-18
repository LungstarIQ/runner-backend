package com.runner.backend.service.event;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.enums.Event;
import com.runner.backend.enums.State;
import com.runner.backend.listener.ErrandStatusListener;
import com.runner.backend.util.ErrandTransitions;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventService {

    private final ErrandStatusListener errandStatusListener;
    public void processEvent(Event event, DbErrand dbErrand, DbUser actor) {
        State from = dbErrand.getStatus();

        if (!ErrandTransitions.isValid(from, event)) {
            throw new IllegalStateException(
                    "Cannot apply " + event + " to errand " + dbErrand.getErrandId() + " in state " + from);
        }

        State to = ErrandTransitions.target(from, event);
        errandStatusListener.applyTransition(dbErrand, from, to, actor);

        log.info("Processed event {} for errand {}: {} -> {}", event, dbErrand.getErrandId(), from, to);
    }
}
