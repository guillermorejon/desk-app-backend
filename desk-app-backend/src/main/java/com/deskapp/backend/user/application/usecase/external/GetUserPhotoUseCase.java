package com.deskapp.backend.user.application.usecase.external;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.deskapp.backend.shared.infrastructure.audit.PhotoIndexAuditEventType;
import com.deskapp.backend.shared.infrastructure.audit.PhotoIndexAuditService;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.port.UserPhotoStorage;
import com.deskapp.backend.user.domain.port.UserPort;
import com.deskapp.backend.user.infrastructure.lucene.LuceneUserPhotoIndexService;

@Service
public class GetUserPhotoUseCase {

	private static final Logger log = LoggerFactory.getLogger(GetUserPhotoUseCase.class);

	private final UserPort userPort;
	private final UserPhotoStorage userPhotoStorage;
	private final LuceneUserPhotoIndexService luceneIndexService;
	private final PhotoIndexAuditService auditService;

	public GetUserPhotoUseCase(UserPort userPort, UserPhotoStorage userPhotoStorage,
			LuceneUserPhotoIndexService luceneIndexService, PhotoIndexAuditService auditService) {
		this.userPort = userPort;
		this.userPhotoStorage = userPhotoStorage;
		this.luceneIndexService = luceneIndexService;
		this.auditService = auditService;
	}

	public Optional<byte[]> execute(ExternalId externalId) {

		Optional<User> userOpt = userPort.findUserByExternalId(externalId);

		if (userOpt.isEmpty()) {

			log.warn("User not found while retrieving photo. ExternalId={}", externalId.value());

			return Optional.empty();
		}

		User user = userOpt.get();

		Optional<String> photoKeyOpt = luceneIndexService.findPhotoPathByUserId(user.getId().value().toString());

		if (photoKeyOpt.isEmpty()) {

			log.warn("Photo not found in Lucene index. Falling back to DB. UserId={}", user.getId().value());
			
			auditService.log(
					user.getId().value(),
					PhotoIndexAuditEventType.LUCENE_MISS,
					"Photo not found in Lucene index"
			);

			if (user.getPhotoKey() == null) {

				log.warn("User has no photoKey in database. UserId={}", user.getId().value());
				
				auditService.log(
						user.getId().value(),
						PhotoIndexAuditEventType.PHOTO_NOT_FOUND,
						"User has no photoKey in database"
				);

				return Optional.empty();
			}

			return userPhotoStorage.loadProfilePhoto(user.getPhotoKey());
		}

		log.info("Photo path resolved from Lucene index. UserId={}, PhotoKey={}", user.getId().value(),
				photoKeyOpt.get());

		return userPhotoStorage.loadProfilePhoto(photoKeyOpt.get());
	}
}