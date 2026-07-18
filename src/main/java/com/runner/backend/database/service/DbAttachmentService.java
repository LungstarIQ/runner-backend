package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbAttachment;
import com.runner.backend.database.repository.AttachmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbAttachmentService {

    private final AttachmentRepository attachmentRepository;

    public DbAttachmentService(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    public DbAttachment save(DbAttachment attachment) {
        return attachmentRepository.save(attachment);
    }

    public List<DbAttachment> getForErrand(Long errandId) {
        return attachmentRepository.findByErrand_ErrandId(errandId);
    }
}
