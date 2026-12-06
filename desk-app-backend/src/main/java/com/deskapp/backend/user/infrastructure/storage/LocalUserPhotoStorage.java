package com.deskapp.backend.user.infrastructure.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPhotoStorage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class LocalUserPhotoStorage implements UserPhotoStorage {

	private static final String BASE_PATH = "storage/users/";
	private static final Logger log = LoggerFactory.getLogger(LocalUserPhotoStorage.class);

	@Override
	public String saveProfilePhoto(UserId userId, byte[] photo) {

		try {

			Path userDirectory = Paths.get(BASE_PATH, userId.value().toString());

			Files.createDirectories(userDirectory);

			Path photoPath = userDirectory.resolve("profile.jpg");

			Files.write(photoPath, photo);

			return "users/" + userId.value() + "/profile.jpg";

		} catch (IOException e) {

			throw new RuntimeException("Error saving profile photo", e);
		}
	}

	@Override
	public Optional<byte[]> loadProfilePhoto(String photoKey) {

		try {

			Path photoPath = Paths.get("storage", photoKey);

			Path defaultAvatarPath = Paths.get("storage", "defaults", "default-avatar.jpeg");

			if (!Files.exists(photoPath)) {
				return Optional.of(Files.readAllBytes(defaultAvatarPath));
			}

			return Optional.of(Files.readAllBytes(photoPath));

		} catch (IOException e) {

			log.error("Error loading photo", e);

			return Optional.empty();
		}
	}
}
