package com.deskapp.backend.reservation.domain.model;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public record ReservationId(UUID value) implements Serializable{
	
	public ReservationId{
		Objects.requireNonNull(value, "El ID no puede ser nulo");
		
	  
	}
	
	public static ReservationId generate() {
		return new ReservationId(UUID.randomUUID());
		
	}
	
	public String toString() {
		return value.toString();
	}
	
	public static ReservationId fromString(String id) {
	    return new ReservationId(UUID.fromString(id));
	}
}
