package com.runner.backend.database.repository;

import com.runner.backend.database.entity.DbVerificationDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VerificationDocumentRepository extends JpaRepository<DbVerificationDocument, Long> {
    List<DbVerificationDocument> findByUser_Id(Long userId);
}
