package com.runner.backend.service.attachment;

import com.runner.backend.model.Attachment;

import java.util.List;

public interface AttachmentService {
    Attachment add(Long errandId, String uploaderFirebaseUid, Attachment attachment);
    List<Attachment> getForErrand(Long errandId);
}
