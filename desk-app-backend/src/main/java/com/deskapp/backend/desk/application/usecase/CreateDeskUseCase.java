package com.deskapp.backend.desk.application.usecase;

import org.springframework.stereotype.Service;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.port.DeskPort;

@Service
public class CreateDeskUseCase {
	private final DeskPort deskPort;

	public CreateDeskUseCase(DeskPort deskPort) {
		this.deskPort = deskPort;
	}
	
	public Desk execute(Desk desk) {
		
		return deskPort.save(desk);
	}
}
