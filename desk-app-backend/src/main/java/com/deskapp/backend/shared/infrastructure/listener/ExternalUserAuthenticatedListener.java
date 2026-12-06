package com.deskapp.backend.shared.infrastructure.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.deskapp.backend.shared.application.event.ExternalUserAuthenticatedEvent;
import com.deskapp.backend.user.application.usecase.external.SyncExternalUseCase;

@Component
public class ExternalUserAuthenticatedListener {

	private final SyncExternalUseCase syncExternalUseCase;

	public ExternalUserAuthenticatedListener(SyncExternalUseCase syncExternalUseCase) {
		this.syncExternalUseCase = syncExternalUseCase;
	}

	@EventListener
	public void onExternalUserAuthenticated(ExternalUserAuthenticatedEvent event) {

		syncExternalUseCase.execute(event.externalId(), event.fullName(), event.email());
	}
}