package com.deskapp.backend.user.domain.model;

import java.util.UUID;

public record ExternalId(UUID value) {
	public ExternalId{
		if (value==null) {
			throw new IllegalArgumentException("El ID proporcionado por el autenticador no puede"
					+ "ser nulo");
		}
	}
}
