package com.deskapp.backend.shared.infrastructure.audit;

import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class PhotoIndexAuditService {

	private final PhotoIndexAuditRepository repository;

	public PhotoIndexAuditService(PhotoIndexAuditRepository repository) {
		this.repository = repository;
	}

	public void log(UUID userId, PhotoIndexAuditEventType eventType, String message) {

		repository.save(new PhotoIndexAuditEntity(userId, eventType, message));
	}
}