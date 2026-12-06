package com.deskapp.backend.office.infrastructure.persistence.repository;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deskapp.backend.office.infrastructure.persistence.entity.OfficeEntity;

public interface OfficeJpaRepository extends JpaRepository<OfficeEntity,UUID>{

	
}
