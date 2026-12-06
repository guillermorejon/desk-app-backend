package com.deskapp.backend.user.application.usecase;

import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class CreateUserUseCase {
	
	private final UserPort port;
	
	
	
	public CreateUserUseCase(UserPort port) {
		this.port = port;
	}


	//TODO validations
	public User execute(User user) {
		return port.save(user);
	}
}
