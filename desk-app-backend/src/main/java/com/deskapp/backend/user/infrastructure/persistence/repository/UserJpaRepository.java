package com.deskapp.backend.user.infrastructure.persistence.repository;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.deskapp.backend.user.infrastructure.persistence.entity.UserEntity;

public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

	Optional<UserEntity> findByExternalId(UUID externalId);
	
	@Query("""
		    SELECT u FROM UserEntity u
		    WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :query, '%'))
		    ORDER BY u.fullName ASC
		""")
		List<UserEntity> searchByName(@Param("query") String query, Pageable pageable);
}
