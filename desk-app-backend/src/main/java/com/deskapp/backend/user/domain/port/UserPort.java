package com.deskapp.backend.user.domain.port;

import java.util.Optional;
import java.util.UUID;

import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;

import java.util.List;

public interface UserPort {
	
	public Optional<User> findById(UserId id);
	public List<User> findAll();
	public Optional<User> findUserByExternalId(ExternalId externalId);
	public User save(User user);
	public void deactivate(UserId id);
	public User update(User user);
	
	List<User> searchByName(String query);
}
