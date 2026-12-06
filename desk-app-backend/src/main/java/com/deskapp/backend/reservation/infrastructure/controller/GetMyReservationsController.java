package com.deskapp.backend.reservation.infrastructure.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.reservation.application.GetMyReservationsUseCase;
import com.deskapp.backend.reservation.application.dto.GetMyReservationsResponse;
import com.deskapp.backend.shared.domain.exception.ConflictException;
import com.deskapp.backend.user.domain.model.ExternalId;

@RestController
@RequestMapping("/api/reservations")
public class GetMyReservationsController {

	private final GetMyReservationsUseCase getMyReservationsUseCase;

	public GetMyReservationsController(GetMyReservationsUseCase getMyReservationsUseCase) {
		this.getMyReservationsUseCase = getMyReservationsUseCase;
	}

	@GetMapping("/me")
	public ResponseEntity<List<GetMyReservationsResponse>> getMyReservations() {

		List<GetMyReservationsResponse> response = getMyReservationsUseCase.execute();

		return ResponseEntity.ok(response);
	}
}
