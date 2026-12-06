package com.deskapp.backend.office.infrastructure.persistence.dto.resquest;

public record OfficeRequest(
		String name,
		String location,
		String mapSvg) {

}
