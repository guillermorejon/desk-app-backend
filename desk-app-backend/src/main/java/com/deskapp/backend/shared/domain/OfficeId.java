package com.deskapp.backend.shared.domain;

import java.util.Objects;
import java.util.UUID;

public record OfficeId(UUID value) {

	public OfficeId {
        Objects.requireNonNull(value, "El UUID de la oficina no puede ser nulo");
    }
	
	public static OfficeId generate() {
        return new OfficeId(UUID.randomUUID());
    }
	
	public static OfficeId fromString(String id) {
        return new OfficeId(UUID.fromString(id));
    }
	
	public static OfficeId of(UUID value) {
	    return new OfficeId(value);
	}
}
