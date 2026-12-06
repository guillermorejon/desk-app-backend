package com.deskapp.backend.user.infrastructure.controller.dto;

import java.util.UUID;

public record UserResponseDTO (
	UUID id,             
    String fullName,
    String email,
    String role,
    String profilePictureUrl
){}
