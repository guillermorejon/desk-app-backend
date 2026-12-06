package com.deskapp.backend.shared.application.event;

import java.util.UUID;

public record ExternalUserAuthenticatedEvent(UUID externalId, String email, String fullName) {

}
