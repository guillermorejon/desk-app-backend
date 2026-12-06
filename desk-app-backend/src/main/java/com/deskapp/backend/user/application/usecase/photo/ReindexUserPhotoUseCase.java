package com.deskapp.backend.user.application.usecase.photo;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.deskapp.backend.shared.infrastructure.audit.PhotoIndexAuditEventType;
import com.deskapp.backend.shared.infrastructure.audit.PhotoIndexAuditService;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;
import com.deskapp.backend.user.infrastructure.lucene.LuceneUserPhotoDocument;
import com.deskapp.backend.user.infrastructure.lucene.LuceneUserPhotoIndexService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ReindexUserPhotoUseCase {

	private static final Logger log = LoggerFactory.getLogger(ReindexUserPhotoUseCase.class);

	private final UserPort userPort;
	private final LuceneUserPhotoIndexService luceneIndexService;
	private final PhotoIndexAuditService auditService;

	public ReindexUserPhotoUseCase(UserPort userPort, LuceneUserPhotoIndexService luceneIndexService,
			PhotoIndexAuditService auditService) {
		this.userPort = userPort;
		this.luceneIndexService = luceneIndexService;
		this.auditService = auditService;
	}

	public void execute(UserId userId) {

		Optional<User> userOpt = userPort.findById(userId);

		if (userOpt.isEmpty()) {

			log.warn("Cannot reindex photo. User not found. UserId={}", userId.value());

			return;
		}

		User user = userOpt.get();

		if (user.getPhotoKey() == null) {

			log.warn("Cannot reindex photo. User has no photoKey. UserId={}", userId.value());

			auditService.log(userId.value(), PhotoIndexAuditEventType.PHOTO_NOT_FOUND,
					"Cannot reindex user photo because photoKey is null");

			return;
		}

		luceneIndexService.index(new LuceneUserPhotoDocument(user.getId().value().toString(),

				user.getPhotoKey()));

		auditService.log(userId.value(), PhotoIndexAuditEventType.REINDEX_EXECUTED,
				"User photo reindexed successfully");

		log.info("User photo reindexed successfully. UserId={}", userId.value());
	}
}
