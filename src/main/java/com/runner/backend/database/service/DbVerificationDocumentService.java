package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbVerificationDocument;
import com.runner.backend.database.repository.VerificationDocumentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbVerificationDocumentService {

    private final VerificationDocumentRepository documentRepository;

    public DbVerificationDocumentService(VerificationDocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public DbVerificationDocument save(DbVerificationDocument document) {
        return documentRepository.save(document);
    }

    public List<DbVerificationDocument> getForUser(Long userId) {
        return documentRepository.findByUser_Id(userId);
    }
}
