package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbAttachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttachmentRepository extends JpaRepository<DbAttachment, Long> {
    List<DbAttachment> findByErrand_ErrandId(Long errandId);
}
