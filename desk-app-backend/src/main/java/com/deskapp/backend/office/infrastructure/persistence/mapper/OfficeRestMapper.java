package com.deskapp.backend.office.infrastructure.persistence.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.infrastructure.persistence.dto.response.OfficeResponse;
import com.deskapp.backend.office.infrastructure.persistence.dto.resquest.OfficeRequest;
import com.deskapp.backend.office.infrastructure.persistence.entity.OfficeEntity;
import com.deskapp.backend.shared.domain.OfficeId;

@Component
public class OfficeRestMapper {
	
	public Office toDomain(OfficeRequest request) {
		if (request == null) return null;
		
		OfficeId id = new OfficeId(UUID.randomUUID());
	
		return new Office(id,request.name(),request.location(),request.mapSvg());
	}
	
	public OfficeResponse toResponse(Office office) {
		if (office == null) return null;
		
		return new OfficeResponse(
	            office.getId().value().toString(),
	            office.getName(),
	            office.getLocation(),
	            office.getMapSvg()
	        );
	}

}
