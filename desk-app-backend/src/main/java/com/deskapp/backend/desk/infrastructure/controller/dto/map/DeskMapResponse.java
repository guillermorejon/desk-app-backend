package com.deskapp.backend.desk.infrastructure.controller.dto.map;

public record DeskMapResponse(String deskId,
		String reservationId,
	    Integer code,
	    boolean available,
	    String userId,
	    String userName,
	    String reservationStatus,
	    Integer posX,
	    Integer posY,
	    Integer rotation
	    ) {
 
}