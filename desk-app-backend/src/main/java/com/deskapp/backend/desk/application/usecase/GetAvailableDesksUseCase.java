package com.deskapp.backend.desk.application.usecase;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.deskapp.backend.desk.application.model.DeskAvailability;
import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.domain.port.DeskPort;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.reservation.domain.port.ReservationQueryPort;
import com.deskapp.backend.shared.domain.OfficeId;
@Service
public class GetAvailableDesksUseCase {

    private final DeskPort deskPort;
    private final ReservationQueryPort reservationQueryPort;

    public GetAvailableDesksUseCase(DeskPort deskPort,
                                   ReservationQueryPort reservationQueryPort) {
        this.deskPort = deskPort;
        this.reservationQueryPort = reservationQueryPort;
    }

    public List<DeskAvailability> execute(OfficeId officeId, ReservationDate date) {

      
        List<Desk> desks = deskPort.findByOfficeId(officeId);

     
        List<Reservation> reservations = reservationQueryPort.findByDate(date);

       
        Set<DeskId> reservedDeskIds = reservations.stream()
        	    .filter(r -> !r.isCancelled()) 
        	    .map(Reservation::getDeskId)
        	    .collect(Collectors.toSet());

      
        return desks.stream()
                .map(d -> new DeskAvailability(
                        d.getId().value().toString(),
                        d.code().value().toString(),
                        d.isActive() && !reservedDeskIds.contains(d.getId())
                ))
                .toList();
    }
}