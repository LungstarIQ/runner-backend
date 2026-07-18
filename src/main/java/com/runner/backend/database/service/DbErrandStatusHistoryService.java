package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbErrandStatusHistory;
import com.runner.backend.database.repository.ErrandStatusHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbErrandStatusHistoryService {

    private final ErrandStatusHistoryRepository historyRepository;

    public DbErrandStatusHistoryService(ErrandStatusHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public DbErrandStatusHistory save(DbErrandStatusHistory history) {
        return historyRepository.save(history);
    }

    public List<DbErrandStatusHistory> getForErrand(Long errandId) {
        return historyRepository.findByErrand_ErrandIdOrderByChangedAtAsc(errandId);
    }
}
