package com.deskapp.backend.reservation.infrastructure.persistence.mapper;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.infrastructure.persistence.entity.DeskEntity;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.infrastructure.persistence.entity.ReservationEntity;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.infrastructure.persistence.entity.UserEntity;

public class ReservationMapper {
	
	
	public static Reservation toDomain(ReservationEntity entity) {
        if (entity == null) return null;

        return Reservation.restore(
            new ReservationId(entity.getId()),               
            new ReservationDate(entity.getReservationDate()),   
            new UserId(entity.getUserId()),            
            new DeskId(entity.getDeskId()),             
            entity.getStatus(),                               
            entity.getCreatedAt(),
            new UserId(entity.getCreatorId())
        );
    }

   
    public static ReservationEntity toEntity(Reservation reservation) {
        if (reservation == null) return null;

        ReservationEntity entity = new ReservationEntity();
        
   
        entity.setId(reservation.getId().value()); 
        entity.setReservationDate(reservation.getReservationDate().value());
        entity.setStatus(reservation.getStatus());
        entity.setCreatedAt(reservation.getCreatedAt());
        entity.setUserId(reservation.getUserId().value());
        entity.setDeskId(reservation.getDeskId().value());
        entity.setCreatorId(reservation.getCreatorId().value());
        
		

   

        return entity;
    }
}
