package com.deskapp.backend.desk.infrastructure.controller.dto;

public record CreateDeskRequest(Integer deskCode,
		String officeId,
		Integer posX,
		Integer posY,
		Integer rotation
		) {

}
