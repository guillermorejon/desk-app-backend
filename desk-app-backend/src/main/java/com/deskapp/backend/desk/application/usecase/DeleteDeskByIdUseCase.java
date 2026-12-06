package com.deskapp.backend.desk.application.usecase;

import org.springframework.stereotype.Service;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.domain.port.DeskPort;

@Service
public class DeleteDeskByIdUseCase {
	
	private final DeskPort port;

	public DeleteDeskByIdUseCase(DeskPort port) {
		this.port = port;
	}
	
	public void execute(DeskId id) {
		
		port.deleteById(id);
	}
}
