package com.deskapp.backend.user.domain.port;

import java.util.Optional;

import com.deskapp.backend.user.domain.model.UserId;

public interface UserPhotoStorage {
	String saveProfilePhoto(
            UserId userId,
            byte[] photo
    );
	
	Optional<byte[]> loadProfilePhoto(
            String photoKey
    );

}
