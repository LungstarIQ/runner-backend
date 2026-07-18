package com.runner.backend.service.attachment;

import com.runner.backend.database.entity.DbAttachment;
import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.service.DbAttachmentService;
import com.runner.backend.database.service.DbErrandService;
import com.runner.backend.database.service.DbUserService;
import com.runner.backend.mapper.AttachmentMapper;
import com.runner.backend.model.Attachment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttachmentServiceImpl implements AttachmentService {

    private final DbAttachmentService dbAttachmentService;
    private final DbErrandService dbErrandService;
    private final DbUserService dbUserService;

    public AttachmentServiceImpl(DbAttachmentService dbAttachmentService, DbErrandService dbErrandService,
                                  DbUserService dbUserService) {
        this.dbAttachmentService = dbAttachmentService;
        this.dbErrandService = dbErrandService;
        this.dbUserService = dbUserService;
    }

    @Override
    public Attachment add(Long errandId, String uploaderFirebaseUid, Attachment attachment) {
        DbErrand errand = dbErrandService.getErrandById(errandId);
        DbUser uploader = dbUserService.getByFirebaseUid(uploaderFirebaseUid).orElseThrow();

        DbAttachment dbAttachment = AttachmentMapper.convertToDbAttachment(attachment, errand, uploader);
        dbAttachment = dbAttachmentService.save(dbAttachment);
        return AttachmentMapper.convertToAttachment(dbAttachment);
    }

    @Override
    public List<Attachment> getForErrand(Long errandId) {
        return dbAttachmentService.getForErrand(errandId).stream()
                .map(AttachmentMapper::convertToAttachment)
                .collect(Collectors.toList());
    }
}
