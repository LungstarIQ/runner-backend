package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbAttachment;
import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbUser;
import com.runner.backend.model.Attachment;

public class AttachmentMapper {

    public static DbAttachment convertToDbAttachment(Attachment attachment, DbErrand errand, DbUser uploadedBy) {
        DbAttachment dbAttachment = new DbAttachment();
        dbAttachment.setAttachmentId(attachment.getAttachmentId());
        dbAttachment.setErrand(errand);
        dbAttachment.setUploadedBy(uploadedBy);
        dbAttachment.setType(attachment.getType());
        dbAttachment.setUrl(attachment.getUrl());
        return dbAttachment;
    }

    public static Attachment convertToAttachment(DbAttachment dbAttachment) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentId(dbAttachment.getAttachmentId());
        attachment.setErrandId(dbAttachment.getErrand().getErrandId());
        attachment.setUploadedById(String.valueOf(dbAttachment.getUploadedBy().getId()));
        attachment.setType(dbAttachment.getType());
        attachment.setUrl(dbAttachment.getUrl());
        attachment.setUploadedAt(dbAttachment.getUploadedAt());
        return attachment;
    }
}
