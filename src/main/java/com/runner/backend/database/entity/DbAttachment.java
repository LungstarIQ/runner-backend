package com.runner.backend.database.entity;

import com.runner.backend.enums.AttachmentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "db_attachment")
public class DbAttachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attachmentId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "errand_id")
    private DbErrand errand;

    @ManyToOne(optional = false)
    @JoinColumn(name = "uploaded_by_id")
    private DbUser uploadedBy;

    @Enumerated(EnumType.STRING)
    private AttachmentType type;

    private String url; // Firebase Storage download URL -- backend never touches raw bytes
    private Instant uploadedAt = Instant.now();
}
