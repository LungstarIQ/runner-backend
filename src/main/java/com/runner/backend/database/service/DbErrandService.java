package com.runner.backend.database.service;

import com.runner.backend.config.ErrandStateMachine;
import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbRunner;
import com.runner.backend.database.repository.ErrandRepository;
import com.runner.backend.enums.ErrandEvent;
import com.runner.backend.enums.ErrandStatus;
import com.runner.backend.exception.EntityNotFoundException;
import com.runner.backend.exception.ErrandAlreadyClaimedException;
import com.runner.backend.listener.ErrandStatusChangedEvent;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.StreamSupport;

@Component
@RequiredArgsConstructor
public class DbErrandService {

    private final ErrandRepository errandRepository;
    private final DbRunnerService dbRunnerService;
    private final ApplicationEventPublisher eventPublisher;
    private final EntityManager entityManager;

    @Transactional
    public DbErrand save(DbErrand errand) {
        return errandRepository.save(errand);
    }

    public DbErrand findById(UUID id) {
        return errandRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Errand not found: " + id));
    }

    public List<DbErrand> retrieveAll() {
        return StreamSupport.stream(errandRepository.findAll().spliterator(), false)
                .toList();
    }

    /**
     * CrudRepository has no saveAndFlush(), so the optimistic-lock check is
     * forced manually via EntityManager.flush() right after save() — inside
     * this try/catch. Without it, the OptimisticLockingFailureException
     * wouldn't surface until transaction commit, bypassing the 409 mapping.
     */
    @Transactional
    public DbErrand claim(UUID errandId, UUID runnerId, ErrandStateMachine stateMachine) {
        DbErrand errand = findById(errandId);
        if (errand.getStatus() != ErrandStatus.POSTED) {
            throw new IllegalStateException("Errand is not available to claim: " + errand.getStatus());
        }
        DbRunner runner = dbRunnerService.findById(runnerId);

        errand.setRunner(runner);
        errand.setStatus(stateMachine.apply(errand.getStatus(), ErrandEvent.CLAIM));

        try {
            DbErrand saved = errandRepository.save(errand);
            entityManager.flush();
            return saved;
        } catch (OptimisticLockingFailureException ex) {
            throw new ErrandAlreadyClaimedException(errandId);
        }
    }

    /**
     * Publishes ErrandStatusChangedEvent instead of writing to a queue table
     * — ErrandStatusChangedListener picks it up after this transaction
     * commits and hands off to OperationMq.
     */
    @Transactional
    public DbErrand transition(UUID errandId, ErrandEvent event, ErrandStateMachine stateMachine) {
        DbErrand errand = findById(errandId);
        ErrandStatus next = stateMachine.apply(errand.getStatus(), event);
        errand.setStatus(next);

        if (next == ErrandStatus.PROCESSING_PAYMENT
                || next == ErrandStatus.COMPLETED
                || next == ErrandStatus.CANCELLED) {
            eventPublisher.publishEvent(new ErrandStatusChangedEvent(errand.getId(), next));
        }

        return errand;
    }
}