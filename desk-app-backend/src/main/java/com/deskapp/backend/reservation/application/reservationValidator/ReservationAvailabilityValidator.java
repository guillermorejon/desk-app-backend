package com.deskapp.backend.reservation.application.reservationValidator;

import org.springframework.stereotype.Component;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.reservation.shared.ReservationMessages;
import com.deskapp.backend.shared.domain.exception.ConflictException;
import com.deskapp.backend.user.domain.model.UserId;

@Component
public class ReservationAvailabilityValidator {
	
	private final ReservationPort reservationPort;
	
	public ReservationAvailabilityValidator(ReservationPort reservationPort) {
		this.reservationPort = reservationPort;
	}
	
	public void validateDeskAvailability(DeskId deskId, ReservationDate date) {
		if (reservationPort.existsByDeskIdAndDate(deskId, date)) {
			throw new ConflictException(ReservationMessages.DESK_ALREADY_RESERVED);
		}
	}
	
	public void validateUserAvailability(UserId userId, ReservationDate date) {
		if (reservationPort.existsByUserIdAndDate(userId, date)) {
			throw new ConflictException(ReservationMessages.USER_ALREADY_HAS_RESERVATION);
		}
	}
}


