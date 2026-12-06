package com.deskapp.backend.reservation.domain.port;

import java.util.List;

import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.user.domain.model.UserId;

public interface ReservationQueryPort {
	
	List<Reservation> findByDate(ReservationDate date);
    
    List<Reservation> findBlockingReservationsByDate(ReservationDate date);
    
    List<Reservation> findByUserOrCreator(UserId userId);
    
}
