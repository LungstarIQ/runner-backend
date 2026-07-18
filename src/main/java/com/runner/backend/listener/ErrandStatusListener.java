package com.runner.backend.listener;

import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbErrandStatusHistory;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbErrandStatusHistoryService;
import com.runner.backend.enums.State;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Persists a transition once EventService has already confirmed it's
 * valid. In your reference project (and this project's earlier draft),
 * this had one @OnTransition-annotated method per edge, dispatched
 * automatically by Spring State Machine. Since that library isn't
 * Framework-7-compatible yet (see EventService's note), there's no
 * framework dispatcher left to hang those annotations off of -- so this
 * is now one plain method that EventService calls directly with the
 * already-resolved (from, to) pair, rather than eight separately
 * annotated methods.
 *
 * Still does the one thing worth keeping from the original design: every
 * transition writes a DbErrandStatusHistory row, so the ticket UI's route
 * line has a real audit trail, not just a single current-status column.
 */
@Component
@Transactional
@Slf4j
@RequiredArgsConstructor
public class ErrandStatusListener {

    private final DbErrandService dbErrandService;
    private final DbErrandStatusHistoryService historyService;

    public void applyTransition(DbErrand dbErrand, State from, State to, DbUser actor) {
        dbErrand.setStatus(to);

        if (to == State.CLAIMED) {
            dbErrand.setClaimedAt(Instant.now());
        } else if (to == State.DELIVERED) {
            dbErrand.setDeliveredAt(Instant.now());
        }

        dbErrandService.saveErrand(dbErrand);

        DbErrandStatusHistory history = new DbErrandStatusHistory();
        history.setErrand(dbErrand);
        history.setFromStatus(from);
        history.setToStatus(to);
        history.setChangedBy(actor);
        historyService.save(history);

        log.info("Errand {} transitioned {} -> {}", dbErrand.getErrandId(), from, to);
    }
}
