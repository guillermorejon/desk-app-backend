package com.deskapp.backend.office.domain.port;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.shared.domain.OfficeId;

public interface OfficePort {
	public Office save(Office office);
	public List<Office> findAll();
	public Optional<Office>findById(OfficeId id);
	
}
