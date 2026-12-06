package com.deskapp.backend.user.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import com.deskapp.backend.user.domain.model.ExternalId;
import com.deskapp.backend.user.domain.model.User;
import com.deskapp.backend.user.domain.model.UserId;
import com.deskapp.backend.user.domain.port.UserPort;
import com.deskapp.backend.user.infrastructure.persistence.entity.UserEntity;
import com.deskapp.backend.user.infrastructure.persistence.mapper.UserMapper;
import com.deskapp.backend.user.infrastructure.persistence.repository.UserJpaRepository;


@Repository
public class SQLUserAdapter implements UserPort {

	private final UserJpaRepository repo;
	
	
	
	public SQLUserAdapter(UserJpaRepository repo) {
		this.repo = repo;
	}

	@Override
	public Optional<User> findById(UserId id) {
		return repo.findById(id.value()).map(UserMapper::toDomain);
				   
	}

	@Override
	public List<User> findAll() {
		return repo.findAll().stream().map(UserMapper::toDomain).toList();
				   			   
	}

	@Override
	public Optional<User> findUserByExternalId(ExternalId externalId) {
		return repo.findByExternalId(externalId.value()).map(UserMapper::toDomain);
				   
	}

	@Override
	public User save(User user) {
		UserEntity entity = UserMapper.toEntity(user);
	    UserEntity savedEntity = repo.save(entity);
	    return UserMapper.toDomain(savedEntity);
	}

	@Override
	public void deactivate(UserId id) {
	}

	@Override
	public User update(User user) {
		return save(user);
	}
	
	@Override
	public List<User> searchByName(String query) {

	    List<UserEntity> entities = repo.searchByName(
	            query,
	            PageRequest.of(0, 10)
	    );

	    return entities.stream()
	            .map(UserMapper::toDomain)
	            .toList();
	}
}
