package com.deskapp.backend.user.infrastructure.controller.auth;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deskapp.backend.user.application.usecase.FindUserByExternalIdUseCase;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.infrastructure.controller.dto.UserResponseDTO;

@RestController
@RequestMapping("/api/users")

public class AuthController {
	
	
	private final FindUserByExternalIdUseCase findUserUseCase;

	public AuthController(FindUserByExternalIdUseCase findUserUseCase) {
		this.findUserUseCase = findUserUseCase;
	}
	
		@GetMapping("/me")
		public ResponseEntity<UserResponseDTO> getMe(@AuthenticationPrincipal OidcUser principal){
			
			if (principal == null) {
	            return ResponseEntity.status(401).build();
	        }
			
			ExternalId externalId = new ExternalId(UUID.fromString(principal.getAttribute("oid")));
			
			return findUserUseCase.execute(externalId)
			        .map(user -> ResponseEntity.ok(new UserResponseDTO(
			            user.getId().value(),
			            user.getFullName(),
			            user.getEmail().value(),
			            user.getRole().name(),
			            "/users/me/photo"
			        )))
			        .orElse(ResponseEntity.status(404).build());
		}
		
		
}
