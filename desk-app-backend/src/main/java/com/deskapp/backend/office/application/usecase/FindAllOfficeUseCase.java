package com.deskapp.backend.office.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.domain.port.OfficePort;

@Service
public class FindAllOfficeUseCase {

		private final OfficePort port;

		public FindAllOfficeUseCase(OfficePort port) {
			
			this.port = port;
		}
		
		public List<Office>execute(){
			
			return port.findAll();
		}
		
		
}
