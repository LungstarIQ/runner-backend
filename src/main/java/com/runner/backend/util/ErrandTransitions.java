package com.runner.backend.util;

import com.runner.backend.enums.Event;
import com.runner.backend.enums.State;

import java.util.EnumMap;
import java.util.Map;

public class ErrandTransitions {

    public static final Map<State, Map<Event, State>> MAP = new EnumMap<>(State.class);

    static {
        MAP.put(State.POSTED, new EnumMap<>(Event.class));
        MAP.get(State.POSTED).put(Event.CLAIM, State.CLAIMED);
        MAP.get(State.POSTED).put(Event.CANCEL, State.CANCELLED);

        MAP.put(State.CLAIMED, new EnumMap<>(Event.class));
        MAP.get(State.CLAIMED).put(Event.START_ERRAND, State.EN_ROUTE);
        MAP.get(State.CLAIMED).put(Event.CANCEL, State.CANCELLED);

        MAP.put(State.EN_ROUTE, new EnumMap<>(Event.class));
        MAP.get(State.EN_ROUTE).put(Event.DELIVER, State.DELIVERED);
        MAP.get(State.EN_ROUTE).put(Event.RAISE_DISPUTE, State.DISPUTED);

        MAP.put(State.DISPUTED, new EnumMap<>(Event.class));
        MAP.get(State.DISPUTED).put(Event.RESOLVE_DISPUTE_DELIVERED, State.DELIVERED);
        MAP.get(State.DISPUTED).put(Event.RESOLVE_DISPUTE_CANCELLED, State.CANCELLED);

        MAP.put(State.DELIVERED, new EnumMap<>(Event.class));  // terminal, no outbound events
        MAP.put(State.CANCELLED, new EnumMap<>(Event.class));  // terminal, no outbound events
    }

    public static boolean isValid(State from, Event event) {
        Map<Event, State> forState = MAP.get(from);
        return forState != null && forState.containsKey(event);
    }

    public static State target(State from, Event event) {
        Map<Event, State> forState = MAP.get(from);
        if (forState == null || !forState.containsKey(event)) {
            throw new IllegalStateException("Invalid event " + event + " for current state " + from);
        }
        return forState.get(event);
    }
}
