package com.deskapp.backend.shared.infrastructure.audit;

public enum PhotoIndexAuditEventType {
    LUCENE_MISS,
    PHOTO_NOT_FOUND,
    INDEX_ERROR,
    REINDEX_EXECUTED
}
