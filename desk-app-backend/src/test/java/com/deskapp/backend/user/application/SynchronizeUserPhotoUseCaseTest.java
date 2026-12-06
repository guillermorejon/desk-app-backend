package com.deskapp.backend.user.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.deskapp.backend.user.application.usecase.photo.SynchronizeUserPhotoUseCase;
import com.deskapp.backend.user.domain.model.Email;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.Role;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPhotoProvider;
import com.deskapp.backend.user.domain.port.UserPhotoStorage;
import com.deskapp.backend.user.domain.port.UserPort;

@ExtendWith(MockitoExtension.class)
class SynchronizeUserPhotoUseCaseTest {

	@Mock
	private UserPhotoProvider userPhotoProvider;

	@Mock
	private UserPhotoStorage userPhotoStorage;

	@Mock
	private UserPort userPort;

	@InjectMocks
	private SynchronizeUserPhotoUseCase useCase;

	@Test
	void shouldSynchronizeUserPhotoSuccessfully() {

		UUID externalUuid = UUID.fromString("11111111-1111-1111-1111-111111111111");

		ExternalId externalId = new ExternalId(externalUuid);

		User user = new User(UserId.generate(), externalId, "Guillermo Rejon", new Email("guillermo@test.com"),
				Role.USER, null);

		byte[] photo = "fake-photo".getBytes();

		when(userPort.findUserByExternalId(externalId)).thenReturn(Optional.of(user));

		when(userPhotoProvider.getProfilePicture(externalId)).thenReturn(Optional.of(photo));

		when(userPhotoStorage.saveProfilePhoto(eq(user.getId()), eq(photo))).thenReturn("users/avatar.jpg");

		Optional<User> result = useCase.execute(externalUuid);

		assertTrue(result.isPresent());

		assertEquals("users/avatar.jpg", result.get().getPhotoKey());

		verify(userPhotoStorage).saveProfilePhoto(user.getId(), photo);

		verify(userPort).save(user);
	}

	@Test
	void shouldReturnEmptyWhenUserDoesNotExist() {

		UUID externalUuid = UUID.fromString("11111111-1111-1111-1111-111111111111");

		ExternalId externalId = new ExternalId(externalUuid);

		when(userPort.findUserByExternalId(externalId)).thenReturn(Optional.empty());

		Optional<User> result = useCase.execute(externalUuid);

		assertTrue(result.isEmpty());

		verify(userPort).findUserByExternalId(externalId);

		verify(userPhotoProvider, never()).getProfilePicture(any());

		verify(userPhotoStorage, never()).saveProfilePhoto(any(), any());

		verify(userPort, never()).save(any());
	}

	@Test
	void shouldReturnEmptyWhenUserHasNoPhoto() {

		UUID externalUuid = UUID.fromString("11111111-1111-1111-1111-111111111111");

		ExternalId externalId = new ExternalId(externalUuid);

		User user = new User(UserId.generate(), externalId, "Guillermo Rejon", new Email("guillermo@test.com"),
				Role.USER, null);

		when(userPort.findUserByExternalId(externalId)).thenReturn(Optional.of(user));

		when(userPhotoProvider.getProfilePicture(externalId)).thenReturn(Optional.empty());

		Optional<User> result = useCase.execute(externalUuid);

		assertTrue(result.isEmpty());

		verify(userPhotoStorage, never()).saveProfilePhoto(any(), any());

		verify(userPort, never()).save(any());
	}

}
