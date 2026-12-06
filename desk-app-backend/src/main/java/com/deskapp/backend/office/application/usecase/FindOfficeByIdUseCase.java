package com.deskapp.backend.office.application.usecase;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.domain.port.OfficePort;
import com.deskapp.backend.shared.domain.OfficeId;
@Service
public class FindOfficeByIdUseCase {
	
	private final OfficePort port;

	public FindOfficeByIdUseCase(OfficePort port) {
		this.port = port;
	}
	
	
	public Optional<Office> execute(OfficeId id) {
		return port.findById(id);
	}
	
}
