package com.deskapp.backend.user.application.usecase;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class FindUserByExternalIdUseCase {

	private final UserPort port;

	public FindUserByExternalIdUseCase(UserPort port) {
		this.port = port;
	}
	
	public Optional<User> execute(ExternalId externalId) {
		return port.findUserByExternalId(externalId);
				
	}
}
