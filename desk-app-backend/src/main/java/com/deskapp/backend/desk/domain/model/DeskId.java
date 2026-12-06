package com.deskapp.backend.desk.domain.model;

import java.util.Objects;
import java.util.UUID;

public record DeskId(UUID value) {
	
	public DeskId {
        Objects.requireNonNull(value, "El UUID del escritorio no puede ser nulo");
    }

    
    public static DeskId generate() {
        return new DeskId(UUID.randomUUID());
    }
    
    public static DeskId fromString(String id) {
        return new DeskId(UUID.fromString(id));
    }
}
