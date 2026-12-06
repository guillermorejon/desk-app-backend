package com.deskapp.backend.desk.application.usecase.map;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.deskapp.backend.desk.application.model.map.DeskMapView;
import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.domain.port.DeskPort;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.port.ReservationQueryPort;
import com.deskapp.backend.shared.domain.OfficeId;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class GetDeskMapUseCase {
    private final DeskPort deskPort;
    private final ReservationQueryPort reservationQueryPort;
    private final UserPort userPort;

    public GetDeskMapUseCase(
        DeskPort deskPort,
        ReservationQueryPort reservationQueryPort,
        UserPort userPort
    ) {
        this.deskPort = deskPort;
        this.reservationQueryPort = reservationQueryPort;
        this.userPort = userPort;
    }

    public List<DeskMapView> execute(OfficeId officeId, ReservationDate date) {

        List<Desk> desks = deskPort.findByOfficeId(officeId);
        List<Reservation> reservations = reservationQueryPort.findBlockingReservationsByDate(date);

        Map<DeskId, Reservation> reservationMap = reservations.stream()
            .collect(Collectors.toMap(
                Reservation::getDeskId,
                r -> r
            ));

        return desks.stream()
            .map(desk -> {

                Reservation reservation = reservationMap.get(desk.getId());

                //mesa libre
                if (reservation == null) {
                    return new DeskMapView(
                        desk.getId().value(),
                        null,
                        desk.code().value(),
                        true,
                        null,
                        null,
                        null,
                        desk.getPosX(), 
                        desk.getPosY(),
                        desk.getRotation()
                    );
                }

                //mesa ocupada
                var user = userPort.findById(reservation.getUserId())
                        .orElse(null);

                String name = user != null ? user.getFullName() : null;
                String userId = reservation.getUserId().value().toString();
                UUID reservationId = reservation.getId().value();
                String reservationStatus = reservation.getStatus().name();
                return new DeskMapView(
                    desk.getId().value(),
                    reservationId,
                    desk.code().value(),
                    false,
                    userId,
                    name,
                    reservationStatus,
                    desk.getPosX(), 
                    desk.getPosY(),
                    desk.getRotation()
                );
            })
            .toList();
    }
}