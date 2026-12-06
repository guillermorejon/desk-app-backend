package com.deskapp.backend.user.infrastructure.persistence.adapter;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.port.UserPhotoProvider;

@Component
public class MicrosoftGraphAdapter implements UserPhotoProvider {

	private final WebClient webClient;

	public MicrosoftGraphAdapter(@Qualifier("graphSyncWebClient") WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public Optional<byte[]> getProfilePicture(ExternalId externalId) {

		try {

			byte[] photo = webClient.get().uri("/users/{id}/photo/$value", externalId.value()).retrieve()
					.bodyToMono(byte[].class).block();

			return Optional.ofNullable(photo);

		} catch (Exception e) {


			return Optional.empty();
		}
	}
}