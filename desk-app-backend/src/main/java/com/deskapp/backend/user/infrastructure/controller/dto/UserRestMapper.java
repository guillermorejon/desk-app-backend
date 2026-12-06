package com.deskapp.backend.user.infrastructure.controller.dto;

import org.springframework.stereotype.Component;

import com.deskapp.backend.user.domain.model.User;

@Component
public class UserRestMapper {
	
		
	
	public UserResponseDTO toResponse(User user) {
        if (user == null) return null;
        String photoUrl="/users/me/photo";
        
        return new UserResponseDTO(
            user.getId().value(),         
            user.getFullName(),
            user.getEmail().value(),
            user.getRole().name(),
            photoUrl
        );
    }
}
