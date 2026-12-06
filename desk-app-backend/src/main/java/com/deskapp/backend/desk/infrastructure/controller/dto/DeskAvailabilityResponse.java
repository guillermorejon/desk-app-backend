package com.deskapp.backend.desk.infrastructure.controller.dto;

public record DeskAvailabilityResponse(
		String deskId,
        String code,
        boolean available) {

}
