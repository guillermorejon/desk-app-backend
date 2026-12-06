package com.deskapp.backend.desk.application.model.map;

import java.util.UUID;

public record DeskMapView(UUID deskId,
		UUID reservationId,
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
