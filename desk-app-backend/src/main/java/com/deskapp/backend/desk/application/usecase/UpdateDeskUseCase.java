package com.deskapp.backend.desk.application.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.port.DeskPort;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UpdateDeskUseCase {
	
	private final DeskPort port;

	public UpdateDeskUseCase(DeskPort port) {
		this.port = port;
	}
	
	@Transactional
	public Desk execute(Desk updatedDesk) {
		if (updatedDesk.getId() == null || !port.existsById(updatedDesk.getId())) {
            throw new EntityNotFoundException("No se puede actualizar: El escritorio no existe.");
        }
		
		return port.updateDesk(updatedDesk);
	}
	
}
