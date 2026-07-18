package com.runner.backend.model;

import com.runner.backend.enums.AttachmentType;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class Attachment {
    private Long attachmentId;
    private Long errandId;
    private String uploadedById;
    private AttachmentType type;
    private String url;
    private Instant uploadedAt;
}
