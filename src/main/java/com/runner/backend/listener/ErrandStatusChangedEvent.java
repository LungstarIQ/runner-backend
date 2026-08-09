package com.runner.backend.listener;

import com.runner.backend.enums.ErrandStatus;
import java.util.UUID;

// Carries only the errandId, not the entity — the listener fires
// AFTER_COMMIT, so it re-fetches fresh rather than risking a detached one.
public record ErrandStatusChangedEvent(UUID errandId, ErrandStatus newStatus) {
}
