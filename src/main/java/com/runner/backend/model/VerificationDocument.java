package com.runner.backend.model;

import com.runner.backend.enums.DocumentType;
import com.runner.backend.enums.VerificationStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class VerificationDocument {
    private Long documentId;
    private String userId;
    private DocumentType type;
    private String fileUrl;
    private VerificationStatus status;
    private Instant uploadedAt;
    private Instant reviewedAt;
    private String reviewerNote;
}
