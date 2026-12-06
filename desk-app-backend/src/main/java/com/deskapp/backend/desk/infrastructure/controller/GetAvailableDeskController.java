
package com.deskapp.backend.desk.infrastructure.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.desk.application.usecase.GetAvailableDesksUseCase;
import com.deskapp.backend.desk.infrastructure.controller.dto.DeskAvailabilityResponse;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.shared.domain.OfficeId;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;

@RestController

@RequestMapping("/api/desks")
@CrossOrigin(origins = "http://localhost:5173")
public class GetAvailableDeskController {
	private final GetAvailableDesksUseCase getAvailableDesksUseCase;

	public GetAvailableDeskController(GetAvailableDesksUseCase getAvailableDesksUseCase) {
		this.getAvailableDesksUseCase = getAvailableDesksUseCase;
	}

	@GetMapping("/available")
	public ResponseEntity<EntityResponse<List<DeskAvailabilityResponse>>> getAvailableDesks(

			@RequestParam String officeId,

			@RequestParam String date) {

		OfficeId office = OfficeId.fromString(officeId);
		ReservationDate reservationDate = new ReservationDate(LocalDate.parse(date));

		var result = getAvailableDesksUseCase.execute(office, reservationDate);

		List<DeskAvailabilityResponse> response = result.stream()
				.map(d -> new DeskAvailabilityResponse(d.deskId().toString(), d.code(), d.available())).toList();

		return ResponseEntity.ok(new EntityResponse<>(response, "Available desks retrieved successfully", true));
	}
}
