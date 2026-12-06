package com.deskapp.backend.reservation.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.shared.ReservationMessages;
import com.deskapp.backend.shared.domain.exception.BusinessException;
import com.deskapp.backend.user.domain.model.UserId;

public class Reservation {

	private final ReservationId id;
	private final UserId userId;
	private final DeskId deskId;
	private final ReservationDate reservationDate;
	private ReservationStatus status;
	private final LocalDateTime createdAt;

	private final UserId creatorId;

	private Reservation(ReservationId id, ReservationDate reservationDate, UserId userId, DeskId deskId,
			ReservationStatus status, LocalDateTime createdAt, UserId creatorId) {
		this.id = Objects.requireNonNull(id);
		this.reservationDate = Objects.requireNonNull(reservationDate);
		this.userId = Objects.requireNonNull(userId);
		this.deskId = Objects.requireNonNull(deskId);
		this.status = Objects.requireNonNull(status);
		this.createdAt = Objects.requireNonNull(createdAt);
		this.creatorId = Objects.requireNonNull(creatorId);
	}

	/**
	 * Crea una reserva nueva desde cero. Estado inicial ACTIVE. Fecha de creación
	 * Ahora.
	 */
	public static Reservation create(ReservationDate reservationDate, UserId ownerId, DeskId deskId, UserId creatorId) {
		ReservationStatus initialStatus;

		if (creatorId.equals(ownerId)) {
			initialStatus = ReservationStatus.ACTIVE;
		} else {
			initialStatus = ReservationStatus.PENDING;
		}
		return new Reservation(ReservationId.generate(), reservationDate, ownerId, deskId, initialStatus,
				LocalDateTime.now(), creatorId);
	}

	// Reconstruye una reserva existente (Infraestructura/Mapper). 

	public static Reservation restore(ReservationId id, ReservationDate reservationDate, UserId userId, DeskId deskId,
			ReservationStatus status, LocalDateTime createdAt, UserId creatorId) {
		return new Reservation(id, reservationDate, userId, deskId, status, createdAt, creatorId);
	}

	public boolean isCancelled() {
		return this.status == ReservationStatus.CANCELLED;

	}

	public boolean isActive() {
		return this.status == ReservationStatus.ACTIVE;
	}

	public void cancel(UserId currentUserId) {

		if (!this.userId.equals(currentUserId) && !this.creatorId.equals(currentUserId)) {

			throw new BusinessException(ReservationMessages.USER_CANNOT_CANCEL_RESERVATION);
		}

		if (this.status == ReservationStatus.CANCELLED) {

			throw new BusinessException(ReservationMessages.RESERVATION_ALREADY_CANCELLED);
		}

		this.status = ReservationStatus.CANCELLED;
	}

	public void confirm(UserId currentUserId) {

		if (!this.userId.equals(currentUserId)) {

			throw new BusinessException(ReservationMessages.USER_CANNOT_CONFIRM_RESERVATION);
		}

		if (isExpired()) {

			throw new BusinessException(ReservationMessages.RESERVATION_EXPIRED);
		}

		if (this.status != ReservationStatus.PENDING) {

			throw new BusinessException(ReservationMessages.ONLY_PENDING_CAN_BE_CONFIRMED);
		}

		this.status = ReservationStatus.ACTIVE;
	}

	public boolean isExpired() {
		return this.status == ReservationStatus.PENDING && this.createdAt.plusHours(3).isBefore(LocalDateTime.now());
	}

	public ReservationId getId() {
		return id;
	}

	public UserId getUserId() {
		return userId;
	}

	public DeskId getDeskId() {
		return deskId;
	}

	public ReservationDate getReservationDate() {
		return reservationDate;
	}

	public ReservationStatus getStatus() {
		return status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public UserId getCreatorId() {
		return creatorId;
	}

}