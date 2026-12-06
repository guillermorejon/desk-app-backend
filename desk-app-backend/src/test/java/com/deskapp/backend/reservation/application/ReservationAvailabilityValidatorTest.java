package com.deskapp.backend.reservation.application;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.application.reservationValidator.ReservationAvailabilityValidator;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.shared.domain.exception.ConflictException;
import com.deskapp.backend.user.domain.model.UserId;

@ExtendWith(MockitoExtension.class)
class ReservationAvailabilityValidatorTest {

	@Mock
	private ReservationPort reservationPort;

	@InjectMocks
	private ReservationAvailabilityValidator validator;

	@Test
	void shouldThrowWhenDeskIsAlreadyReserved() {

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(reservationPort.existsByDeskIdAndDate(deskId, date)).thenReturn(true);

		assertThrows(ConflictException.class, () -> validator.validateDeskAvailability(deskId, date));
	}

	@Test
	void shouldThrowWhenUserAlreadyHasReservation() {

		UserId userId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(reservationPort.existsByUserIdAndDate(userId, date)).thenReturn(true);

		assertThrows(ConflictException.class, () -> validator.validateUserAvailability(userId, date));
	}

	@Test
	void shouldAllowDeskWhenItIsAvailable() {

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(reservationPort.existsByDeskIdAndDate(deskId, date)).thenReturn(false);

		validator.validateDeskAvailability(deskId, date);
	}

	@Test
	void shouldAllowUserWhenUserHasNoReservation() {

		UserId userId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(reservationPort.existsByUserIdAndDate(userId, date)).thenReturn(false);

		validator.validateUserAvailability(userId, date);
	}

}