package com.runner.backend.service.verification;

import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.entity.DbVerificationDocument;
import com.runner.backend.database.service.DbUserService;
import com.runner.backend.database.service.DbVerificationDocumentService;
import com.runner.backend.enums.VerificationStatus;
import com.runner.backend.mapper.VerificationDocumentMapper;
import com.runner.backend.model.VerificationDocument;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class VerificationServiceImpl implements VerificationService {

    private final DbVerificationDocumentService dbDocumentService;
    private final DbUserService dbUserService;

    public VerificationServiceImpl(DbVerificationDocumentService dbDocumentService, DbUserService dbUserService) {
        this.dbDocumentService = dbDocumentService;
        this.dbUserService = dbUserService;
    }

    @Override
    public VerificationDocument upload(String userFirebaseUid, VerificationDocument document) {
        DbUser user = dbUserService.getByFirebaseUid(userFirebaseUid).orElseThrow();
        DbVerificationDocument dbDoc = VerificationDocumentMapper.convertToDbDocument(document, user);
        dbDoc.setStatus(VerificationStatus.PENDING);
        dbDoc = dbDocumentService.save(dbDoc);

        if (user.getVerificationStatus() == VerificationStatus.UNVERIFIED) {
            user.setVerificationStatus(VerificationStatus.PENDING);
            dbUserService.saveUser(user);
        }
        return VerificationDocumentMapper.convertToDocument(dbDoc);
    }

    @Override
    public VerificationDocument reviewManually(Long documentId, boolean approve, String note) {
        // Deliberately manual -- flip via an admin-only endpoint or direct
        // DB update for now, per "verification can wait" from earlier.
        // No automated ID-checking logic lives here yet.
        throw new UnsupportedOperationException(
                "Manual review only for now -- update DbVerificationDocument.status directly, or wire this up when ready.");
    }
}
