package com.deskapp.backend.user.infrastructure.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.deskapp.backend.user.application.event.UserSynchronizedEvent;
import com.deskapp.backend.user.application.usecase.photo.SynchronizeUserPhotoUseCase;
import com.deskapp.backend.user.infrastructure.lucene.LuceneUserPhotoDocument;
import com.deskapp.backend.user.infrastructure.lucene.LuceneUserPhotoIndexService;

@Component
public class UserSynchronizedListener {

	private final SynchronizeUserPhotoUseCase useCase;
	private final LuceneUserPhotoIndexService luceneUserPhotoIndexService;

	public UserSynchronizedListener(SynchronizeUserPhotoUseCase useCase,
			LuceneUserPhotoIndexService luceneUserPhotoIndexService) {
		this.useCase = useCase;
		this.luceneUserPhotoIndexService = luceneUserPhotoIndexService;
	}

	@Async
	@EventListener
	public void onUserSynchronized(UserSynchronizedEvent event) {

		useCase.execute(event.externalId()).ifPresent(user ->

		luceneUserPhotoIndexService.index(new LuceneUserPhotoDocument(user.getId().value().toString(),

				user.getPhotoKey())));
	}
}