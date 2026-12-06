package com.deskapp.backend.user.application.event;

import java.util.UUID;

public record UserSynchronizedEvent(
		UUID userId,
        UUID externalId) {

}
