package com.deskapp.backend.reservation.application;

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
public class CancelReservationUseCase {
	private final ReservationPort reservationPort;
	private final CurrentUserProvider currentUserProvider;

	public CancelReservationUseCase(ReservationPort reservationPort, CurrentUserProvider currentUserProvider) {
		this.reservationPort = reservationPort;
		this.currentUserProvider = currentUserProvider;
	}

	@Transactional
	public void execute(ReservationId reservationId) {
		UserId currentUserId = currentUserProvider.getCurrentUserId();
		
		Reservation reservation = reservationPort.findById(reservationId)
				.orElseThrow(() -> new NotFoundException(ReservationMessages.RESERVATION_NOT_FOUND));

		reservation.cancel(currentUserId);

		reservationPort.save(reservation);

	}
}
