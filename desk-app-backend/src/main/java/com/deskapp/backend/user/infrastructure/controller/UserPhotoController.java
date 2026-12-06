package com.deskapp.backend.user.infrastructure.controller;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.user.application.usecase.external.GetUserPhotoUseCase;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;

@RestController
@RequestMapping("/api/users")
public class UserPhotoController {

	private final GetUserPhotoUseCase getPhotoUseCase;
	private final UserPort userPort;

	public UserPhotoController(GetUserPhotoUseCase getPhotoUseCase, UserPort userPort) {
		this.getPhotoUseCase = getPhotoUseCase;
		this.userPort = userPort;
	}

	@GetMapping("/me/photo")
	public ResponseEntity<byte[]> getMyPhoto(@AuthenticationPrincipal OidcUser principal) {

		if (principal == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}

		String azureIdStr = principal.getAttribute("oid");

		return servePhoto(new ExternalId(UUID.fromString(azureIdStr)));
	}

	@GetMapping("/{id}/photo")
	public ResponseEntity<byte[]> getUserPhoto(@PathVariable String id) {

		try {

			Optional<com.deskapp.backend.user.domain.model.User> userOpt = userPort
					.findById(new UserId(UUID.fromString(id)));

			if (userOpt.isEmpty()) {
				return ResponseEntity.notFound().build();
			}

			return servePhoto(userOpt.get().getExternalId());

		} catch (IllegalArgumentException e) {

			return ResponseEntity.badRequest().build();
		}
	}

	private ResponseEntity<byte[]> servePhoto(ExternalId externalId) {

		Optional<byte[]> photoOpt = getPhotoUseCase.execute(externalId);

		if (photoOpt.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)
				.cacheControl(CacheControl.maxAge(1, TimeUnit.DAYS).cachePublic()).body(photoOpt.get());
	}
}