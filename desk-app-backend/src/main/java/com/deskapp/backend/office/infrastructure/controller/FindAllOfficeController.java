package com.deskapp.backend.office.infrastructure.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.office.application.usecase.FindAllOfficeUseCase;
import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.infrastructure.persistence.dto.response.OfficeResponse;
import com.deskapp.backend.office.infrastructure.persistence.mapper.OfficeRestMapper;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;

@RestController
@RequestMapping("/api/offices")
public class FindAllOfficeController {
	
	
	private final FindAllOfficeUseCase useCase;
	private final OfficeRestMapper mapper;
	public FindAllOfficeController(FindAllOfficeUseCase useCase, OfficeRestMapper mapper) {
		this.useCase = useCase;
		this.mapper = mapper;
	}
	
	@GetMapping("/all")
	public ResponseEntity<EntityResponse<List<OfficeResponse>>> showAll(){
		
		List<Office> listOffices = useCase.execute();
		
		List<OfficeResponse> allOffices = listOffices.stream().map(mapper::toResponse).toList();
		
		EntityResponse<List<OfficeResponse>> body = new EntityResponse<>(allOffices,"",true);
			
		return ResponseEntity.status(HttpStatus.CREATED).body(body);
	}
	
	
}
