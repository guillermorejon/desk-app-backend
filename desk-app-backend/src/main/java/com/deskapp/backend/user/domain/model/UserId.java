package com.deskapp.backend.user.domain.model;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public record UserId(UUID value) implements Serializable{
	
	public UserId{
		
	        Objects.requireNonNull(value, "El ID del usuario no puede ser nulo");
	    }
		
	public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }
	
	public String toString() {
        return value.toString();
    }
	
	public static UserId fromString(String id) {
	    return new UserId(UUID.fromString(id));
	}
	
}
