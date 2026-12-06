package com.deskapp.backend.user.domain.model;

import java.util.UUID;

public class User {
	
	private UserId id;
	private ExternalId externalId;
	private Email email;
	private String fullName;
	private String photoKey;

	private Role role;
	
	
	public User(UserId id,ExternalId externalId,String fullName,Email email,Role role, String photoKey) {
		this.id = id;
		this.externalId = externalId;
		this.email = email;
		this.fullName = fullName;
		this.role = role;
		this.photoKey = photoKey;
	}
	
	public static User createNew(ExternalId externalId, String fullName, Email email, String photoKey) {
		
		return new User(
					UserId.generate(),
					externalId,
					fullName,
					email,
					Role.USER,
					null
		);
	}

	public UserId getId() {
		return id;
	}

	public void setId(UserId id) {
		this.id = id;
	}

	public ExternalId getExternalId() {
		return externalId;
	}

	public void setExternalId(ExternalId externalId) {
		this.externalId = externalId;
	}

	public Email getEmail() {
		return email;
	}

	public void setEmail(Email email) {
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
