package com.deskapp.backend.user.infrastructure.controller.admin;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.user.application.usecase.photo.ReindexUserPhotoUseCase;
import com.deskapp.backend.user.domain.model.UserId;

@RestController
@RequestMapping("/api/admin/photos")
public class AdminPhotoIndexController {

	private final ReindexUserPhotoUseCase reindexUseCase;

	public AdminPhotoIndexController(ReindexUserPhotoUseCase reindexUseCase) {
		this.reindexUseCase = reindexUseCase;
	}

	@PostMapping("/reindex/{userId}")
	public ResponseEntity<Void> reindexPhoto(@PathVariable String userId) {

		reindexUseCase.execute(new UserId(UUID.fromString(userId)));

		return ResponseEntity.ok().build();
	}
}