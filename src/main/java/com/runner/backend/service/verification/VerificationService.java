package com.runner.backend.service.verification;

import com.runner.backend.model.VerificationDocument;

public interface VerificationService {
    VerificationDocument upload(String userFirebaseUid, VerificationDocument document);
    // No automated checking for now, by design -- see reviewManually.
    // Deferred until you're ready to wire up Smile ID / iiDENTIFii.
    VerificationDocument reviewManually(Long documentId, boolean approve, String note);
}
