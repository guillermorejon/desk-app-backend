package com.deskapp.backend.user.infrastructure.persistence.entity;

import java.util.UUID;

import com.deskapp.backend.user.domain.model.Email;
import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.Role;
import com.deskapp.backend.user.domain.model.UserId;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "app_users")
public class UserEntity {
	
	
	@Id
    @Column(columnDefinition = "UUID")
    private UUID id;
	
	@Column(name = "external_id",unique = true,nullable = false)

	private UUID externalId;
	
	@Column(unique = true,nullable=false)

	private String email;
	
	@Column(name = "full_name")
	private String fullName;
	
	
	@Enumerated(EnumType.STRING)
	@Column(name = "role", nullable = false)
	private Role role;
	
	@Column(name = "photo_key")
	private String photoKey;
	
	public UserEntity() {}
	
	public UserEntity(UUID id, UUID externalId,String fullName,Role role) {
		this.id = id;
		this.externalId = externalId;
		this.fullName = fullName;
		this.role = role;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getExternalId() {
		return externalId;
	}

	public void setExternalId(UUID externalId) {
		this.externalId = externalId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getPhotoKey() {
		return photoKey;
	}

	public void setPhotoKey(String photoKey) {
		this.photoKey = photoKey;
	}
	
	
	

}
