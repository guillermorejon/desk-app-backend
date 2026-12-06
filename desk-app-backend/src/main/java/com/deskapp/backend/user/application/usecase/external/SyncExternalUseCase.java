package com.deskapp.backend.user.application.usecase.external;

import java.util.Optional;
import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.deskapp.backend.user.application.event.UserSynchronizedEvent;
import com.deskapp.backend.user.domain.model.Email;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class SyncExternalUseCase {

	private final UserPort port;
	private final ApplicationEventPublisher publisher;

	public SyncExternalUseCase(UserPort port, ApplicationEventPublisher publisher) {
		this.port = port;
		this.publisher = publisher;
	}

	public User execute(UUID rawExternalId, String fullName, String rawEmail) {

		ExternalId externalId = new ExternalId(rawExternalId);
		Email email = new Email(rawEmail);

		Optional<User> userOpt = port.findUserByExternalId(externalId);

		User savedUser;

		if (userOpt.isPresent()) {

			User existingUser = userOpt.get();

			existingUser.setFullName(fullName);

			savedUser = port.save(existingUser);

		} else {

			User newUser = User.createNew(externalId, fullName, email, null);

			savedUser = port.save(newUser);
		}

		publisher.publishEvent(new UserSynchronizedEvent(savedUser.getId().value(), savedUser.getExternalId().value()));

		return savedUser;
	}
}