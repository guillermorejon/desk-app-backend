package com.deskapp.backend.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.domain.port.DeskPort;
import com.deskapp.backend.desk.shared.DeskMessages;
import com.deskapp.backend.reservation.application.reservationValidator.ReservationAvailabilityValidator;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.shared.domain.exception.NotFoundException;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.domain.model.UserId;

@Service
public class CreateReservationUseCase {

	private final ReservationPort reservationPort;
	private final DeskPort deskPort;
	private final ReservationAvailabilityValidator validator;
	private final CurrentUserProvider currentUserProvider;

	public CreateReservationUseCase(ReservationPort reservationPort, DeskPort deskPort,
			ReservationAvailabilityValidator validator, CurrentUserProvider currentUserProvider) {
		this.reservationPort = reservationPort;
		this.deskPort = deskPort;
		this.validator = validator;
		this.currentUserProvider = currentUserProvider;
	}

	@Transactional
	public ReservationId execute(UserId ownerId, DeskId deskId, ReservationDate date) {

		UserId creatorId = currentUserProvider.getCurrentUserId();

		Desk desk = deskPort.findById(deskId).orElseThrow(() -> new NotFoundException(DeskMessages.DESK_NOT_FOUND));

		desk.ensureIsActive();

		validator.validateDeskAvailability(deskId, date);

		validator.validateUserAvailability(ownerId, date);

		Reservation reservation = Reservation.create(date, ownerId, deskId, creatorId);

		reservationPort.save(reservation);

		return reservation.getId();
	}

}
