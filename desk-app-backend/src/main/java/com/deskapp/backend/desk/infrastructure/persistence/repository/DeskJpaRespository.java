package com.deskapp.backend.desk.infrastructure.persistence.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.infrastructure.persistence.entity.DeskEntity;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.infrastructure.persistence.entity.ReservationEntity;

public interface DeskJpaRespository extends JpaRepository<DeskEntity,UUID> {
	List<DeskEntity> findByOfficeId(UUID officeId);

	
}
