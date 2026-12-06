package com.deskapp.backend.reservation.infrastructure.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.reservation.application.CancelReservationUseCase;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;

@RestController
@RequestMapping("/api/reservations")
public class CancelReservationController {

	private final CancelReservationUseCase cancelReservationUseCase;

	public CancelReservationController(CancelReservationUseCase cancelReservationUseCase) {
		this.cancelReservationUseCase = cancelReservationUseCase;
	}

	@DeleteMapping("/cancel/{id}")
	public ResponseEntity<EntityResponse<Void>> cancelReservation(@PathVariable String id) {

		ReservationId reservationId = new ReservationId(UUID.fromString(id));

		cancelReservationUseCase.execute(reservationId);

		return ResponseEntity.ok(new EntityResponse<>(null, "Reservation cancelled successfully", true));
	}
}
