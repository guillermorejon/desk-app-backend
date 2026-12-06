package com.deskapp.backend.reservation.infrastructure.persistence.dto.create;

public record CreateReservationRequest(
		String ownerId,
        String deskId,
        String date) 
{}
