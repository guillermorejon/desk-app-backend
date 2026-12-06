package com.deskapp.backend.user.application.usecase;

import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class DeactivateUserUseCase {

		private final UserPort port;

		public DeactivateUserUseCase(UserPort port) {
			
			this.port = port;
		}
		
		public void execute(UserId id) {
			port.deactivate(id);
		}
		
}
