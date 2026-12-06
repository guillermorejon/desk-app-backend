package com.deskapp.backend.reservation.application;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.reservation.shared.ReservationMessages;
import com.deskapp.backend.shared.domain.exception.NotFoundException;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.domain.model.UserId;

@Service
public class ConfirmReservationUseCase {

	private final ReservationPort reservationPort;
	private final CurrentUserProvider currentUserProvider;

	public ConfirmReservationUseCase(ReservationPort reservationPort, CurrentUserProvider currentUserProvider) {
		this.reservationPort = reservationPort;
		this.currentUserProvider = currentUserProvider;
	}

	@Transactional
	public void execute(String reservationId) {

		UserId currentUserId = currentUserProvider.getCurrentUserId();

		Reservation reservation = reservationPort.findById(new ReservationId(UUID.fromString(reservationId)))
				.orElseThrow(() -> new NotFoundException(ReservationMessages.RESERVATION_NOT_FOUND));

		reservation.confirm(currentUserId);

		reservationPort.save(reservation);
	}
}
