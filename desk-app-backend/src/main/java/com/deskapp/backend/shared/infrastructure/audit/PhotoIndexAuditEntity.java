package com.deskapp.backend.shared.infrastructure.audit;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "photo_index_audit")
public class PhotoIndexAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID userId;

    @Enumerated(EnumType.STRING)
    private PhotoIndexAuditEventType eventType;

    private String message;

    private LocalDateTime createdAt;

    protected PhotoIndexAuditEntity() {
    }

    public PhotoIndexAuditEntity(
            UUID userId,
            PhotoIndexAuditEventType eventType,
            String message
    ) {
        this.userId = userId;
        this.eventType = eventType;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public PhotoIndexAuditEventType getEventType() {
        return eventType;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
