package com.runner.backend.mapper;

import com.runner.backend.database.entity.DbUser;
import com.runner.backend.database.entity.DbVerificationDocument;
import com.runner.backend.model.VerificationDocument;

public class VerificationDocumentMapper {

    public static DbVerificationDocument convertToDbDocument(VerificationDocument doc, DbUser user) {
        DbVerificationDocument dbDoc = new DbVerificationDocument();
        dbDoc.setDocumentId(doc.getDocumentId());
        dbDoc.setUser(user);
        dbDoc.setType(doc.getType());
        dbDoc.setFileUrl(doc.getFileUrl());
        dbDoc.setStatus(doc.getStatus());
        return dbDoc;
    }

    public static VerificationDocument convertToDocument(DbVerificationDocument dbDoc) {
        VerificationDocument doc = new VerificationDocument();
        doc.setDocumentId(dbDoc.getDocumentId());
        doc.setUserId(String.valueOf(dbDoc.getUser().getId()));
        doc.setType(dbDoc.getType());
        doc.setFileUrl(dbDoc.getFileUrl());
        doc.setStatus(dbDoc.getStatus());
        doc.setUploadedAt(dbDoc.getUploadedAt());
        doc.setReviewedAt(dbDoc.getReviewedAt());
        doc.setReviewerNote(dbDoc.getReviewerNote());
        return doc;
    }
}
