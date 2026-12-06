package com.deskapp.backend.desk.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.domain.port.DeskPort;
import com.deskapp.backend.desk.infrastructure.persistence.entity.DeskEntity;
import com.deskapp.backend.desk.infrastructure.persistence.mapper.DeskMapper;
import com.deskapp.backend.desk.infrastructure.persistence.repository.DeskJpaRespository;
import com.deskapp.backend.shared.domain.OfficeId;
@Repository
public class SQLDeskAdapter implements DeskPort {

	
	private final DeskJpaRespository repo;
	
    
	public SQLDeskAdapter(DeskJpaRespository repo) {
		this.repo = repo;
	}

	public List<Desk> findByOfficeId(OfficeId officeId) {
        return repo.findByOfficeId(officeId.value())
                   .stream()
                   .map(DeskMapper::toDomain)
                   .collect(Collectors.toList());
    }

	@Override
	public Optional<Desk> findById(DeskId id) {
        return repo.findById(id.value())
                   .map(DeskMapper::toDomain);
    }

	@Override
	public Desk save(Desk newDesk) {
		DeskEntity entity = repo.save(DeskMapper.toEntity(newDesk));
		
		return DeskMapper.toDomain(entity);
		
	}

	@Override
	public void deleteById(DeskId id) {
		
		repo.deleteById(id.value());
		
	}

	@Override
	public Desk updateDesk(Desk updatedDesk) {
			DeskEntity entity = DeskMapper.toEntity(updatedDesk);
		return DeskMapper.toDomain(repo.save(entity));
	}

	@Override
	public boolean existsById(DeskId id) {
		
		return repo.existsById(id.value());
	}
	
	
}