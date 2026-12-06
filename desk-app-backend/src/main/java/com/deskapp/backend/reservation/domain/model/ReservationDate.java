package com.deskapp.backend.reservation.domain.model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Objects;

public record ReservationDate(LocalDate value) {
	
	public ReservationDate{
		Objects.requireNonNull(value,"La fecha de reserva no puede estar vacía");
		
		
//		if (value.isBefore(LocalDate.now())) {
//            throw new IllegalArgumentException("La fecha de la reserva no puede ser en el pasado");
//        }
//		
		
	}
	
	public String toString() {
		return value.toString();
	}
	
	public boolean isWeekend() {
		DayOfWeek day = value.getDayOfWeek();
		return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
	}
}
