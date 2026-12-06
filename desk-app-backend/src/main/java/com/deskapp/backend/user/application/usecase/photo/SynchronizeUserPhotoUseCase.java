package com.deskapp.backend.user.application.usecase.photo;

import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPhotoProvider;
import com.deskapp.backend.user.domain.port.UserPhotoStorage;
import com.deskapp.backend.user.domain.port.UserPort;

@Service
public class SynchronizeUserPhotoUseCase {

	private static final Logger log = LoggerFactory.getLogger(SynchronizeUserPhotoUseCase.class);

	private final UserPhotoProvider userPhotoProvider;
	private final UserPhotoStorage userPhotoStorage;
	private final UserPort userPort;

	public SynchronizeUserPhotoUseCase(UserPhotoProvider userPhotoProvider, UserPhotoStorage userPhotoStorage,
			UserPort userPort) {
		this.userPhotoProvider = userPhotoProvider;
		this.userPhotoStorage = userPhotoStorage;
		this.userPort = userPort;
	}

	public Optional<User> execute(UUID rawExternalId) {

		ExternalId externalId = new ExternalId(rawExternalId);

		Optional<User> userOpt = userPort.findUserByExternalId(externalId);

		if (userOpt.isEmpty()) {

			log.warn("User not found for photo synchronization. ExternalId={}", rawExternalId);

			return Optional.empty();
		}

		User user = userOpt.get();

		Optional<byte[]> photoOpt = userPhotoProvider.getProfilePicture(externalId);

		if (photoOpt.isEmpty()) {

			log.info("User has no profile photo. UserId={}", user.getId().value());

			return Optional.empty();
		}

		String photoKey = userPhotoStorage.saveProfilePhoto(user.getId(), photoOpt.get());

		user.setPhotoKey(photoKey);

		userPort.save(user);

		log.info("Profile photo synchronized successfully. UserId={}, PhotoKey={}", user.getId().value(), photoKey);

		return Optional.of(user);
	}
}