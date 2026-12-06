package com.deskapp.backend.user.infrastructure.persistence.mapper;

import com.deskapp.backend.user.domain.model.Email;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.infrastructure.persistence.entity.UserEntity;

public class UserMapper {
	
	
	public static User toDomain(UserEntity entity) {
        if (entity == null) return null;

        return new User(
            new UserId(entity.getId()),          
            new ExternalId(entity.getExternalId()), 
            entity.getFullName(),
            new Email(entity.getEmail()),
            entity.getRole(),
            entity.getPhotoKey()
        );
    }
	
	public static UserEntity toEntity(User user) {
        if (user == null) return null;

        UserEntity entity = new UserEntity();
        
        
        entity.setId(user.getId().value());
        entity.setExternalId(user.getExternalId().value()); 
        
     
        entity.setEmail(user.getEmail().value());
        
        entity.setFullName(user.getFullName());
        entity.setRole(user.getRole());
        entity.setPhotoKey(user.getPhotoKey());

        return entity;
    }
	
	
}
