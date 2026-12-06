package com.deskapp.backend.desk.application.model;

public record DeskAvailability (
		String deskId,
		String code,
		boolean available
) {

}
