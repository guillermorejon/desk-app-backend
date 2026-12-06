package com.deskapp.backend.desk.infrastructure.controller.map;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.desk.application.usecase.map.GetDeskMapUseCase;
import com.deskapp.backend.desk.infrastructure.controller.dto.map.DeskMapResponse;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.shared.domain.OfficeId;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;
@RestController
@RequestMapping("/api/desks")
public class GetDeskMapController {
	private final GetDeskMapUseCase useCase;

    public GetDeskMapController(GetDeskMapUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/map")
    public ResponseEntity<EntityResponse<List<DeskMapResponse>>> getDeskMap(
            @RequestParam String officeId,
            @RequestParam String date
    ) {

        OfficeId office = OfficeId.fromString(officeId);
        ReservationDate reservationDate = new ReservationDate(LocalDate.parse(date));
        

        var result = useCase.execute(office, reservationDate);

        List<DeskMapResponse> response = result.stream()
                .map(d -> new DeskMapResponse(
                        d.deskId().toString(),
                        d.reservationId() != null ? d.reservationId().toString() : null,
                        d.code(),
                        d.available(),
                        d.userId(),
                        d.userName(),
                        d.reservationStatus(),
                        d.posX(),                     
                        d.posY(),
                        d.rotation()
                        
                ))
                .toList();

        return ResponseEntity.ok(
                new EntityResponse<>(response, "Desk map retrieved", true)
        );
    }
}
