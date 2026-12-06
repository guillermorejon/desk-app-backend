package com.deskapp.backend.office.application.usecase;

import org.springframework.stereotype.Service;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.domain.port.OfficePort;

@Service
public class CreateOfficeUseCase {
	
	private final OfficePort port;

	public CreateOfficeUseCase(OfficePort port) {
		this.port = port;
	}
	 
	public Office execute(Office office) {
		
		return port.save(office);
	}
	
	
}
