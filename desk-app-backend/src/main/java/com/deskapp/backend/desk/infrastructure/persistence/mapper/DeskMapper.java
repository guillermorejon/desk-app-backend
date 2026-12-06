package com.deskapp.backend.desk.infrastructure.persistence.mapper;

import org.springframework.context.annotation.Configuration;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskCode;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.desk.infrastructure.persistence.entity.DeskEntity;
import com.deskapp.backend.shared.domain.OfficeId;
@Configuration
public class DeskMapper {

    public static Desk toDomain(DeskEntity entity) {
        if (entity == null) return null;

        return new Desk(
            new DeskId(entity.getId()),            
            new DeskCode(entity.getCode()),        
            entity.isActive(),
            new OfficeId(entity.getOfficeId()),                
            entity.getPosX(), 
            entity.getPosY(),
            entity.getRotation()
            
        );
    }

    public static DeskEntity toEntity(Desk domain) {
        if (domain == null) return null;

        return new DeskEntity(
            domain.getId().value(),    
            domain.code().value(),   
            domain.isActive(),
            domain.getOfficeId().value(),
            domain.getPosX(), 
            domain.getPosY(),
            domain.getRotation()
        );
    }
}