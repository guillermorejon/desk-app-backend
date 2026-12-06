package com.deskapp.backend.office.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.domain.port.OfficePort;
import com.deskapp.backend.office.infrastructure.persistence.entity.OfficeEntity;
import com.deskapp.backend.office.infrastructure.persistence.mapper.OfficeRestMapper;
import com.deskapp.backend.office.infrastructure.persistence.mapper.OfficePersistenceMapper;
import com.deskapp.backend.office.infrastructure.persistence.repository.OfficeJpaRepository;
import com.deskapp.backend.shared.domain.OfficeId;
@Repository
public class SQLOfficeAdapter implements OfficePort {
	
	private final OfficeJpaRepository repo;
	private final OfficePersistenceMapper mapper;
	public SQLOfficeAdapter(OfficeJpaRepository repo,OfficePersistenceMapper mapper) {
		this.repo = repo;
		this.mapper = mapper;
	}

	@Override
	public Office save(Office office) {
		OfficeEntity entity = repo.save(mapper.toEntity(office));
		return mapper.toDomain(entity);
	}

	@Override
	public List<Office> findAll() {
		
	return repo.findAll().stream().map(mapper::toDomain).toList();
		
	}

	@Override
	public Optional<Office> findById(OfficeId id) {
		return repo.findById(id.value()).map(mapper::toDomain);
	}

}
