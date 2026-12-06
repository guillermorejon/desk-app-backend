package com.deskapp.backend.reservation.infrastructure.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.reservation.application.ConfirmReservationUseCase;
import com.deskapp.backend.shared.domain.exception.ConflictException;
import com.deskapp.backend.user.domain.model.ExternalId;

@RestController
@RequestMapping("api/reservations")
public class ConfirmReservationController {
	
	private final ConfirmReservationUseCase confirmReservationUseCase;
	
	
	public ConfirmReservationController(ConfirmReservationUseCase confirmReservationUseCase) {
		this.confirmReservationUseCase = confirmReservationUseCase;
	}


	@PostMapping("/{id}/confirm")
    public ResponseEntity<Void> confirmReservation(
            @PathVariable String id
    ) {
        
        confirmReservationUseCase.execute(id);

        return ResponseEntity.ok().build();
    }

}
