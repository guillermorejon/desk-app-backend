package com.deskapp.backend.shared.infrastructure.audit;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotoIndexAuditRepository extends JpaRepository<PhotoIndexAuditEntity, UUID> {
}
