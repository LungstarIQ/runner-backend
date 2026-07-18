package com.runner.backend.database.entity;

import com.runner.backend.enums.DocumentType;
import com.runner.backend.enums.VerificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "db_verification_document")
public class DbVerificationDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private DbUser user;

    @Enumerated(EnumType.STRING)
    private DocumentType type;

    private String fileUrl;

    @Enumerated(EnumType.STRING)
    private VerificationStatus status = VerificationStatus.PENDING;

    private Instant uploadedAt = Instant.now();
    private Instant reviewedAt;
    private String reviewerNote;
}
