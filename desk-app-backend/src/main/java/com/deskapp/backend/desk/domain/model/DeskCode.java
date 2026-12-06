package com.deskapp.backend.desk.domain.model;

import java.util.Objects;
import java.util.regex.Pattern;

public record DeskCode(Integer value) {
	
	
	public DeskCode{
		Objects.requireNonNull(value,"El código del escritorio no puede estar vacío");
		
		if (value < 0) {
            throw new IllegalArgumentException(
                "El código del escritorio debe ser un número positivo. Valor recibido: " + value
            );
        }
	}
}
