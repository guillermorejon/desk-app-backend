package com.deskapp.backend.reservation.infrastructure.persistence.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.deskapp.backend.reservation.domain.model.ReservationStatus;
import com.deskapp.backend.reservation.infrastructure.persistence.entity.ReservationEntity;

public interface ReservationJpaRepository extends JpaRepository<ReservationEntity, UUID> {

	List<ReservationEntity> findByUserId(UUID userId);

	List<ReservationEntity> findByReservationDate(LocalDate date);

	boolean existsByDeskIdAndReservationDate(UUID deskId, LocalDate date);

	boolean existsByUserIdAndReservationDate(UUID userId, LocalDate date);

	List<ReservationEntity> findByDeskId(UUID deskId);

	boolean existsByDeskIdAndReservationDateAndStatus(UUID deskId, LocalDate date, ReservationStatus status);

	boolean existsByUserIdAndReservationDateAndStatus(UUID userId, LocalDate date, ReservationStatus status);


	List<ReservationEntity> findByReservationDateAndStatusIn(LocalDate date, List<ReservationStatus> statuses);

	@Query("""
			    SELECT r FROM ReservationEntity r
			    WHERE r.userId = :userId OR r.creatorId = :userId
			    ORDER BY r.reservationDate DESC
			""")
	List<ReservationEntity> findByUserOrCreator(@Param("userId") UUID userId);

	List<ReservationEntity> findByStatusAndCreatedAtBefore(ReservationStatus status, LocalDateTime createdAt);

	boolean existsByDeskIdAndReservationDateAndStatusIn(UUID deskId, LocalDate date, List<ReservationStatus> statuses);

	boolean existsByUserIdAndReservationDateAndStatusIn(UUID userId, LocalDate date, List<ReservationStatus> statuses);
}
