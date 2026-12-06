package com.deskapp.backend.reservation.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.domain.model.ReservationStatus;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.reservation.shared.ReservationMessages;
import com.deskapp.backend.shared.domain.exception.BusinessException;
import com.deskapp.backend.shared.domain.exception.NotFoundException;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.domain.model.UserId;

@ExtendWith(MockitoExtension.class)
class ConfirmReservationUseCaseTest {

	@Mock
	private ReservationPort reservationPort;

	@Mock
	private CurrentUserProvider currentUserProvider;

	@InjectMocks
	private ConfirmReservationUseCase useCase;

	@Test
	void shouldConfirmReservationSuccessfully() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		ReservationId reservationId = ReservationId.generate();

		Reservation reservation = Reservation.restore(reservationId, new ReservationDate(LocalDate.now().plusDays(1)),
				ownerId, DeskId.generate(), ReservationStatus.PENDING, LocalDateTime.now(), creatorId);

		when(currentUserProvider.getCurrentUserId()).thenReturn(ownerId);

		when(reservationPort.findById(reservationId)).thenReturn(Optional.of(reservation));

		useCase.execute(reservationId.toString());

		verify(reservationPort).save(reservation);
	}

	@Test
	void shouldThrowWhenReservationDoesNotExist() {

		UserId currentUser = UserId.fromString("11111111-1111-1111-1111-111111111111");

		ReservationId reservationId = ReservationId.generate();

		when(currentUserProvider.getCurrentUserId()).thenReturn(currentUser);

		when(reservationPort.findById(reservationId)).thenReturn(Optional.empty());

		NotFoundException exception = assertThrows(NotFoundException.class,
				() -> useCase.execute(reservationId.toString()));

		assertEquals(ReservationMessages.RESERVATION_NOT_FOUND, exception.getMessage());

		verify(reservationPort, never()).save(any());
	}

	@Test
	void shouldThrowWhenAnotherUserTriesToConfirmReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId anotherUser = UserId.fromString("22222222-2222-2222-2222-222222222222");

		UserId creatorId = UserId.fromString("33333333-3333-3333-3333-333333333333");

		ReservationId reservationId = ReservationId.generate();

		Reservation reservation = Reservation.restore(reservationId, new ReservationDate(LocalDate.now().plusDays(1)),
				ownerId, DeskId.generate(), ReservationStatus.PENDING, LocalDateTime.now(), creatorId);

		when(currentUserProvider.getCurrentUserId()).thenReturn(anotherUser);

		when(reservationPort.findById(reservationId)).thenReturn(Optional.of(reservation));

		BusinessException exception = assertThrows(BusinessException.class,
				() -> useCase.execute(reservationId.toString()));

		assertEquals(ReservationMessages.USER_CANNOT_CONFIRM_RESERVATION, exception.getMessage());

		verify(reservationPort, never()).save(any());
	}

	@Test
	void shouldThrowWhenReservationIsExpired() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		ReservationId reservationId = ReservationId.generate();

		Reservation reservation = Reservation.restore(reservationId, new ReservationDate(LocalDate.now().plusDays(1)),
				ownerId, DeskId.generate(), ReservationStatus.PENDING, LocalDateTime.now().minusHours(2), creatorId);

		when(currentUserProvider.getCurrentUserId()).thenReturn(ownerId);

		when(reservationPort.findById(reservationId)).thenReturn(Optional.of(reservation));

		BusinessException exception = assertThrows(BusinessException.class,
				() -> useCase.execute(reservationId.toString()));

		assertEquals(ReservationMessages.RESERVATION_EXPIRED, exception.getMessage());

		verify(reservationPort, never()).save(any());
	}

}