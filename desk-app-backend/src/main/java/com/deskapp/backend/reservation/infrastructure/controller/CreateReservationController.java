package com.deskapp.backend.reservation.infrastructure.controller;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.application.CreateReservationUseCase;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.infrastructure.persistence.dto.create.CreateReservationRequest;
import com.deskapp.backend.reservation.infrastructure.persistence.dto.create.CreateReservationResponse;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;
import com.deskapp.backend.user.domain.model.UserId;

import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/api/reservations")
public class CreateReservationController {
	private final CreateReservationUseCase createReservationUseCase;

	public CreateReservationController(CreateReservationUseCase createReservationUseCase) {
		this.createReservationUseCase = createReservationUseCase;
	}

	@PutMapping
	public ResponseEntity<EntityResponse<CreateReservationResponse>> createReservation(
			@RequestBody CreateReservationRequest request) {

		
		UserId ownerId = new UserId(UUID.fromString(request.ownerId()));

		DeskId deskId = new DeskId(UUID.fromString(request.deskId()));
		ReservationDate date = new ReservationDate(LocalDate.parse(request.date()));

		ReservationId reservationId = createReservationUseCase.execute(ownerId, deskId, date);

		CreateReservationResponse response = new CreateReservationResponse(reservationId.toString());

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new EntityResponse<>(response, "Reservation created successfully", true));

	}
}
