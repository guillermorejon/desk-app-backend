package com.deskapp.backend.reservation.application.dto;

public record GetMyReservationsResponse(
		String id,
        String deskId,
        Integer deskCode,
        String ownerId,
        String ownerName,
        String date,
        String status,
        ReservationRole role) {

}
