package com.deskapp.backend.office.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import org.springframework.stereotype.Component;

import com.deskapp.backend.office.domain.model.Office;
import com.deskapp.backend.office.infrastructure.persistence.entity.OfficeEntity;
import com.deskapp.backend.shared.domain.OfficeId;
@Component
public class OfficePersistenceMapper {
	public Office toDomain(OfficeEntity entity) {
        if (entity == null) return null;

        return new Office(
            new OfficeId(entity.getId()), 
            entity.getName(),
            entity.getLocation(),
            entity.getMapSvg()
        );
    }

    public OfficeEntity toEntity(Office domain) {
        if (domain == null) return null;

        OfficeEntity entity = new OfficeEntity();
        entity.setId(domain.getId().value()); 
        entity.setName(domain.getName());
        entity.setLocation(domain.getLocation());
        entity.setMapSvg(domain.getMapSvg());
        
        return entity;
    }
}
