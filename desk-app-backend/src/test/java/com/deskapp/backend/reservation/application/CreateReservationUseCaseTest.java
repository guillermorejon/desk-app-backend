package com.deskapp.backend.reservation.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.domain.port.DeskPort;
import com.deskapp.backend.desk.shared.DeskMessages;
import com.deskapp.backend.reservation.application.reservationValidator.ReservationAvailabilityValidator;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.shared.domain.exception.BusinessException;
import com.deskapp.backend.shared.domain.exception.NotFoundException;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.domain.model.UserId;

@ExtendWith(MockitoExtension.class)
class CreateReservationUseCaseTest {

	@Mock
	private ReservationPort reservationPort;

	@Mock
	private DeskPort deskPort;

	@Mock
	private ReservationAvailabilityValidator validator;

	@Mock
	private CurrentUserProvider currentUserProvider;

	@Mock
	private Desk desk;

	@InjectMocks
	private CreateReservationUseCase useCase;

	@Test
	void shouldCreateReservationSuccessfully() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(currentUserProvider.getCurrentUserId()).thenReturn(creatorId);

		when(deskPort.findById(deskId)).thenReturn(Optional.of(desk));

		ReservationId reservationId = useCase.execute(ownerId, deskId, date);

		assertNotNull(reservationId);

		verify(deskPort).findById(deskId);

		verify(validator).validateDeskAvailability(deskId, date);

		verify(validator).validateUserAvailability(ownerId, date);

		verify(reservationPort).save(org.mockito.ArgumentMatchers.any());
	}

	@Test
	void shouldThrowWhenDeskDoesNotExist() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(currentUserProvider.getCurrentUserId()).thenReturn(creatorId);

		when(deskPort.findById(deskId)).thenReturn(Optional.empty());

		NotFoundException exception = assertThrows(NotFoundException.class,
				() -> useCase.execute(ownerId, deskId, date));

		assertEquals(DeskMessages.DESK_NOT_FOUND, exception.getMessage());
	}

	@Test
	void shouldNotSaveReservationWhenDeskDoesNotExist() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(currentUserProvider.getCurrentUserId()).thenReturn(creatorId);

		when(deskPort.findById(deskId)).thenReturn(Optional.empty());

		assertThrows(NotFoundException.class, () -> useCase.execute(ownerId, deskId, date));

		verify(reservationPort, never()).save(any());

		verify(validator, never()).validateDeskAvailability(any(), any());

		verify(validator, never()).validateUserAvailability(any(), any());
	}

	@Test
	void shouldThrowWhenDeskIsInactive() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(currentUserProvider.getCurrentUserId()).thenReturn(creatorId);

		when(deskPort.findById(deskId)).thenReturn(Optional.of(desk));

		doThrow(new BusinessException("Desk is not active")).when(desk).ensureIsActive();

		BusinessException exception = assertThrows(BusinessException.class,
				() -> useCase.execute(ownerId, deskId, date));

		assertEquals("Desk is not active", exception.getMessage());

		verify(reservationPort, never()).save(any());

		verify(validator, never()).validateDeskAvailability(any(), any());

		verify(validator, never()).validateUserAvailability(any(), any());
	}

	@Test
	void shouldValidateDeskAndUserAvailabilityBeforeSavingReservation() {

		UserId ownerId = UserId.fromString("11111111-1111-1111-1111-111111111111");

		UserId creatorId = UserId.fromString("22222222-2222-2222-2222-222222222222");

		DeskId deskId = DeskId.generate();

		ReservationDate date = new ReservationDate(LocalDate.now().plusDays(1));

		when(currentUserProvider.getCurrentUserId()).thenReturn(creatorId);

		when(deskPort.findById(deskId)).thenReturn(Optional.of(desk));

		useCase.execute(ownerId, deskId, date);

		verify(validator).validateDeskAvailability(deskId, date);

		verify(validator).validateUserAvailability(ownerId, date);

		verify(reservationPort).save(any());
	}
	
	

}
