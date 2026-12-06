package com.deskapp.backend.shared.infrastructure.config;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import com.deskapp.backend.shared.application.event.ExternalUserAuthenticatedEvent;
import com.deskapp.backend.user.application.usecase.FindUserByExternalIdUseCase;
import com.deskapp.backend.user.domain.model.ExternalId;

@Service
public class CustomOidcUserService extends OidcUserService {

	private final FindUserByExternalIdUseCase useCase;
	private final ApplicationEventPublisher publisher;

	public CustomOidcUserService(FindUserByExternalIdUseCase useCase, ApplicationEventPublisher publisher) {
		this.useCase = useCase;
		this.publisher = publisher;
	}

	@Override
	public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {

		OidcUser oidcUser = super.loadUser(userRequest);

		String rawAzureId = oidcUser.getAttribute("oid");
		String fullName = oidcUser.getFullName();
		String email = oidcUser.getEmail();

		UUID externalId = null;

		if (rawAzureId != null) {
			externalId = UUID.fromString(rawAzureId);

			publisher.publishEvent(new ExternalUserAuthenticatedEvent(externalId, email, fullName));
		}

		Set<GrantedAuthority> authorities = new HashSet<>(oidcUser.getAuthorities());

		if (externalId != null) {

			ExternalId userExternalId = new ExternalId(externalId);

			useCase.execute(userExternalId).ifPresent(user -> {
				authorities.add(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
			});
		}

		return new DefaultOidcUser(authorities, oidcUser.getIdToken(), oidcUser.getUserInfo());
	}
}