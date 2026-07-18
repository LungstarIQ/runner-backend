package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbErrandStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ErrandStatusHistoryRepository extends JpaRepository<DbErrandStatusHistory, Long> {
    List<DbErrandStatusHistory> findByErrand_ErrandIdOrderByChangedAtAsc(Long errandId);
}
