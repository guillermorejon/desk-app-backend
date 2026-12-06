package com.deskapp.backend.office.infrastructure.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.office.application.usecase.CreateOfficeUseCase;
import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.infrastructure.persistence.dto.response.OfficeResponse;
import com.deskapp.backend.office.infrastructure.persistence.dto.resquest.OfficeRequest;
import com.deskapp.backend.office.infrastructure.persistence.mapper.OfficeRestMapper;
import com.deskapp.backend.shared.infrastructure.dto.EntityResponse;

@RestController
@RequestMapping("/api/offices")
@PreAuthorize("hasAuthority('ADMIN')")
public class CreateOfficeController {
	
	private final CreateOfficeUseCase useCase;
	private final OfficeRestMapper restMapper;
	
	public CreateOfficeController(CreateOfficeUseCase useCase, OfficeRestMapper restMapper) {
		this.useCase = useCase;
		this.restMapper = restMapper;
	} 
	
	
	
	@PostMapping("/add")
	
	public ResponseEntity<EntityResponse<OfficeResponse>> addOffice(@RequestBody OfficeRequest request){
		Office officeDomain = restMapper.toDomain(request);
		
		Office createdOffice = useCase.execute(officeDomain);
		
		OfficeResponse officeResponse = restMapper.toResponse(createdOffice);
		
		EntityResponse<OfficeResponse> body = new EntityResponse<>(
				officeResponse,"Oficina"+ officeResponse.name()+"creada",true);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(body);
	}
}
