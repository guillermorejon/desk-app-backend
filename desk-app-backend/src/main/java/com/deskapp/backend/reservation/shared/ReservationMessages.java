package com.deskapp.backend.reservation.shared;

public final class ReservationMessages {

	private ReservationMessages() {
	}

	public static final String RESERVATION_CONFLICT = "A reservation already exists for this desk or user on the selected date.";

	public static final String RESERVATION_NOT_FOUND = "Reservation not found";

	public static final String RESERVATION_EXPIRED = "Reservation expired";

	public static final String USER_NOT_PART_OF_RESERVATION = "User is not part of this reservation";

	public static final String DESK_ALREADY_RESERVED = "Desk is already reserved for this day";

	public static final String USER_ALREADY_HAS_RESERVATION = "User already has a reservation for this date";

	public static final String USER_CANNOT_CANCEL_RESERVATION = "Only owner or creator can cancel reservation";

	public static final String RESERVATION_ALREADY_CANCELLED = "Reservation already cancelled";

	public static final String USER_CANNOT_CONFIRM_RESERVATION = "Only reservation owner can confirm reservation";

	public static final String ONLY_PENDING_CAN_BE_CONFIRMED = "Only pending reservations can be confirmed";
}