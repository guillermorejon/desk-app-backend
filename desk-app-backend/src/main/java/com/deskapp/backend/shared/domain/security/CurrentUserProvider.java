package com.deskapp.backend.shared.domain.security;

import com.deskapp.backend.user.domain.model.UserId;

public interface CurrentUserProvider {
	
	UserId getCurrentUserId();

}
