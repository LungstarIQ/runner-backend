package com.runner.backend.enums;

/**
 * The errand FSM's states. Deliberately flat -- no sub-states -- because
 * an errand is one task, not a multi-stage order with a product catalog.
 *
 * Note: in your reference project, State/Event are actually imported from
 * com.embo.fsm.model (see DbOrder's import), even though the intended
 * layout says the enums folder owns "all enums with events and state".
 * I've gone with what you specified here -- State/Event live in enums --
 * worth tidying the original project to match, so they're not split
 * across two packages there.
 */
public enum State {
    POSTED,
    CLAIMED,
    EN_ROUTE,
    DELIVERED,
    CANCELLED,
    DISPUTED
}
