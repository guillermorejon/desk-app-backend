package com.deskapp.backend.user.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class FindAllUsersUseCase {
	
	private final UserPort port;

	public FindAllUsersUseCase(UserPort port) {

		this.port = port;
	}
	
	//TODO validations
	public List<User> execute(){
	
		return port.findAll();
	
	}
	
}
