package com.deskapp.backend.reservation.domain.port;

import java.util.Optional;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.user.domain.model.UserId;

public interface ReservationPort {
	
	  	void save(Reservation reservation);
	  
	    boolean existsByDeskIdAndDate(DeskId deskId, ReservationDate date);
	 
	    boolean existsByUserIdAndDate(UserId userId, ReservationDate date);
	 
	    Optional<Reservation> findById(ReservationId id);
	}
