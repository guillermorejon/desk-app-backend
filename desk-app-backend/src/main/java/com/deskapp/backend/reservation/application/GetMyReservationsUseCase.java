package com.deskapp.backend.reservation.application;

import java.util.List;

import org.springframework.stereotype.Service;

import com.deskapp.backend.desk.domain.port.DeskPort;
import com.deskapp.backend.desk.shared.DeskMessages;
import com.deskapp.backend.reservation.application.dto.GetMyReservationsResponse;
import com.deskapp.backend.reservation.application.dto.ReservationRole;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.port.ReservationQueryPort;
import com.deskapp.backend.reservation.shared.ReservationMessages;
import com.deskapp.backend.shared.domain.exception.BusinessException;
import com.deskapp.backend.shared.domain.exception.NotFoundException;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.application.usecase.FindUserByExternalIdUseCase;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;
import com.deskapp.backend.user.shared.UserMessages;

@Service
public class GetMyReservationsUseCase {

	private final ReservationQueryPort reservationQueryPort;
	private final CurrentUserProvider currentUserProvider;
	private final DeskPort deskPort;
	private final UserPort userPort;

	public GetMyReservationsUseCase(ReservationQueryPort reservationQueryPort, CurrentUserProvider currentUserProvider,
			DeskPort deskPort, UserPort userPort) {
		this.reservationQueryPort = reservationQueryPort;
		this.currentUserProvider = currentUserProvider;
		this.deskPort = deskPort;
		this.userPort = userPort;
	}

	public List<GetMyReservationsResponse> execute() {

		UserId currentUserId = currentUserProvider.getCurrentUserId();

		// 🔹 2. Obtener reservas
		List<Reservation> reservations = reservationQueryPort.findByUserOrCreator(currentUserId);

		// 🔹 3. Mapear + calcular role
		return reservations.stream().map(reservation -> mapToResponse(reservation, currentUserId)).toList();
	}

	private GetMyReservationsResponse mapToResponse(Reservation reservation, UserId currentUserId) {

		ReservationRole role;

		var desk = deskPort.findById(reservation.getDeskId())
				.orElseThrow(() -> new NotFoundException(DeskMessages.DESK_NOT_FOUND));

		var owner = userPort.findById(reservation.getUserId())
				.orElseThrow(() -> new NotFoundException(UserMessages.USER_NOT_FOUND));

		String ownerId = owner.getId().value().toString();
		String ownerName = owner.getFullName();
		Integer deskCode = desk.code().value();

		if (reservation.getUserId().equals(currentUserId)) {
			role = ReservationRole.OWNER;
		} else if (reservation.getCreatorId().equals(currentUserId)) {
			role = ReservationRole.CREATOR;
		} else {
			throw new BusinessException(ReservationMessages.USER_NOT_PART_OF_RESERVATION);
		}

		return new GetMyReservationsResponse(reservation.getId().toString(), reservation.getDeskId().value().toString(),
				deskCode, ownerId, ownerName, reservation.getReservationDate().value().toString(),
				reservation.getStatus().name(), role);
	}
}