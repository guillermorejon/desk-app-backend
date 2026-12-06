package com.deskapp.backend.user.domain.port;

import java.util.Optional;

import com.deskapp.backend.user.domain.model.ExternalId;

public interface UserPhotoProvider {
	Optional<byte[]> getProfilePicture(ExternalId externalId);
}
