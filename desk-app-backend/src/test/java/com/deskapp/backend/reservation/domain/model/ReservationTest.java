package com.deskapp.backend.reservation.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.shared.domain.exception.BusinessException;
import com.deskapp.backend.reservation.shared.ReservationMessages;

class ReservationTest {

	@Test
	void shouldConfirmReservationWhenOwnerConfirmsPendingReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.PENDING,
				LocalDateTime.now(), creatorId);

		reservation.confirm(ownerId);

		assertEquals(ReservationStatus.ACTIVE, reservation.getStatus());
	}

	@Test
	void shouldThrowWhenReservationIsExpired() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.PENDING,
				LocalDateTime.now().minusHours(4), creatorId);

		BusinessException exception = assertThrows(BusinessException.class, () -> reservation.confirm(ownerId));

		assertEquals(ReservationMessages.RESERVATION_EXPIRED, exception.getMessage());
	}

	@Test
	void shouldThrowWhenAnotherUserTriesToConfirmReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		UserId anotherUser = UserId.fromString("33333333-3333-3333-3333-333333333333");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.PENDING,
				LocalDateTime.now(), creatorId);

		BusinessException exception = assertThrows(BusinessException.class, () -> reservation.confirm(anotherUser));

		assertEquals(ReservationMessages.USER_CANNOT_CONFIRM_RESERVATION, exception.getMessage());
	}

	@Test
	void shouldThrowWhenConfirmingNonPendingReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.ACTIVE,
				LocalDateTime.now(), creatorId);

		BusinessException exception = assertThrows(BusinessException.class, () -> reservation.confirm(ownerId));

		assertEquals(ReservationMessages.ONLY_PENDING_CAN_BE_CONFIRMED, exception.getMessage());
	}

	@Test
	void shouldCancelReservationWhenOwnerCancels() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.ACTIVE,
				LocalDateTime.now(), creatorId);

		reservation.cancel(ownerId);

		assertEquals(ReservationStatus.CANCELLED, reservation.getStatus());
	}

	@Test
	void shouldCancelReservationWhenCreatorCancels() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.ACTIVE,
				LocalDateTime.now(), creatorId);

		reservation.cancel(creatorId);

		assertEquals(ReservationStatus.CANCELLED, reservation.getStatus());
	}

	@Test
	void shouldThrowWhenUnauthorizedUserCancelsReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		UserId unauthorizedUser = UserId.fromString("33333333-3333-3333-3333-333333333333");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(), ReservationStatus.ACTIVE,
				LocalDateTime.now(), creatorId);

		BusinessException exception = assertThrows(BusinessException.class, () -> reservation.cancel(unauthorizedUser));

		assertEquals(ReservationMessages.USER_CANNOT_CANCEL_RESERVATION, exception.getMessage());
	}

	@Test
	void shouldThrowWhenCancellingAlreadyCancelledReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		Reservation reservation = Reservation.restore(ReservationId.generate(),
				new ReservationDate(LocalDate.now().plusDays(1)), ownerId, DeskId.generate(),
				ReservationStatus.CANCELLED, LocalDateTime.now(), creatorId);

		BusinessException exception = assertThrows(BusinessException.class, () -> reservation.cancel(ownerId));

		assertEquals(ReservationMessages.RESERVATION_ALREADY_CANCELLED, exception.getMessage());
	}
}