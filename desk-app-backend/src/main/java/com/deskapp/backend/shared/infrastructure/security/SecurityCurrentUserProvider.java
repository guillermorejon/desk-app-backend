package com.deskapp.backend.shared.infrastructure.security;

import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Component;

import com.deskapp.backend.shared.domain.exception.NotFoundException;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;
import com.deskapp.backend.user.shared.UserMessages;

@Component
public class SecurityCurrentUserProvider implements CurrentUserProvider {

	private final UserPort userPort;

	public SecurityCurrentUserProvider(UserPort userPort) {
		this.userPort = userPort;
	}

	@Override
	public UserId getCurrentUserId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OidcUser principal = (OidcUser) authentication.getPrincipal();

		String oid = principal.getAttribute("oid");

		ExternalId externalId = new ExternalId(UUID.fromString(oid));

		User user = userPort.findUserByExternalId(externalId)
				.orElseThrow(() -> new NotFoundException(UserMessages.USER_NOT_FOUND));

		return user.getId();
	}
}