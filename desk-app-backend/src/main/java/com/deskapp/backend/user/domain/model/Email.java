package com.deskapp.backend.user.domain.model;

public record Email (String value) {
	public Email {
        if (value == null || !value.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Formato de email no válido");
        }
	}
}
