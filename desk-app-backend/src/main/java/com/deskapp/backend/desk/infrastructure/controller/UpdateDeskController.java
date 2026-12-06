package com.deskapp.backend.desk.infrastructure.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.desk.application.usecase.UpdateDeskUseCase;
import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.infrastructure.controller.dto.CreateDeskRequest;
import com.deskapp.backend.desk.infrastructure.controller.dto.DeskRestMapper;
import com.deskapp.backend.desk.infrastructure.controller.dto.map.DeskMapResponse;
import com.deskapp.backend.desk.infrastructure.persistence.mapper.DeskMapper;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*")
@RequestMapping("api/desks")
@PreAuthorize("hasRole('ADMIN')")
public class UpdateDeskController {
	
	private final UpdateDeskUseCase useCase;
	
	
	public UpdateDeskController(UpdateDeskUseCase useCase) {
		this.useCase = useCase;
	}
	
	
	
	
	@PutMapping("/update/{id}")
	
	public ResponseEntity<EntityResponse<DeskMapResponse>> updateDesk(@PathVariable String id,@RequestBody CreateDeskRequest request){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		Desk deskToUpdate = DeskRestMapper.toDomain(request);
		
		DeskId deskId = new DeskId(UUID.fromString(id));
		
		deskToUpdate.setId(deskId);
		
		Desk updatedDesk = useCase.execute(deskToUpdate);
		
		DeskMapResponse response = DeskRestMapper.toResponse(updatedDesk);
		
		EntityResponse<DeskMapResponse> body = new EntityResponse<>(response,"Escritorio actualizado",true);
		
		return ResponseEntity.status(HttpStatus.OK).body(body);
		
	}
}
