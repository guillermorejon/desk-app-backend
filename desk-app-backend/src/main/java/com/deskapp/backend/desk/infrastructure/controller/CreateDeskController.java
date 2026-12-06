package com.deskapp.backend.desk.infrastructure.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.desk.application.usecase.CreateDeskUseCase;
import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.infrastructure.controller.dto.CreateDeskRequest;
import com.deskapp.backend.desk.infrastructure.controller.dto.DeskRestMapper;
import com.deskapp.backend.desk.infrastructure.controller.dto.map.DeskMapResponse;
import com.deskapp.backend.desk.infrastructure.persistence.mapper.DeskMapper;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;

@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*")
@RestController
@RequestMapping("/api/desks")
@PreAuthorize("hasRole('ADMIN')")
public class CreateDeskController {

	private final CreateDeskUseCase createDeskUseCase;
    private final DeskMapper deskMapper;
    
    public CreateDeskController(CreateDeskUseCase createDeskUseCase, DeskMapper deskMapper) {
        this.createDeskUseCase = createDeskUseCase;
        this.deskMapper = deskMapper;
    }
    
    @PostMapping("/add")
    public ResponseEntity<EntityResponse<DeskMapResponse>> createDesk(@RequestBody CreateDeskRequest request){
    	Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    	Desk deskToCreate = DeskRestMapper.toDomain(request);
    	
    	Desk savedDesk = createDeskUseCase.execute(deskToCreate);
    	
    	DeskMapResponse response = DeskRestMapper.toResponse(savedDesk);
    	
    	EntityResponse<DeskMapResponse> body = new EntityResponse<>(response,"Escritorio creado",true);
    	
    	return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }
}
