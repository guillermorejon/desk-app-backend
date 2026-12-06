package com.deskapp.backend.user.application.usecase;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class FindUserByIdUseCase {
	
	private final UserPort port;

	public FindUserByIdUseCase(UserPort port) {
		
		this.port = port;
	}
	
	//TODO Validations
	public Optional<User>execute(UserId id){
		return port.findById(id);
	}
	
}
