package com.deskapp.backend.desk.infrastructure.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.desk.application.usecase.DeleteDeskByIdUseCase;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.infrastructure.persistence.mapper.DeskMapper;

@RestController
@RequestMapping("/api/desks")
public class DeleteDeskByIdController {
	
	private final DeleteDeskByIdUseCase useCase;
	private final DeskMapper mapper;
	
	public DeleteDeskByIdController(DeleteDeskByIdUseCase useCase, DeskMapper mapper) {
		this.useCase = useCase;
		this.mapper = mapper;
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> delete (@PathVariable String id){
		DeskId deskId = DeskId.fromString(id);
		useCase.execute(deskId);
		
		return ResponseEntity.noContent().build();
	}
	
}
