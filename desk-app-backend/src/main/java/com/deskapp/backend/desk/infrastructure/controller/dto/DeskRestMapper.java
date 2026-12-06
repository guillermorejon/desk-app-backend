package com.deskapp.backend.desk.infrastructure.controller.dto;

import java.util.UUID;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskCode;
import com.deskapp.backend.desk.infrastructure.controller.dto.map.DeskMapResponse;
import com.deskapp.backend.shared.domain.OfficeId;

public class DeskRestMapper {

	public static Desk toDomain(CreateDeskRequest request) {
        
        return Desk.create(
            new DeskCode(request.deskCode()),         
            OfficeId.fromString(request.officeId()), 
            true,                                 
            request.posX(),
            request.posY(),
            request.rotation()
        );
    }
	
	public static DeskMapResponse toResponse(Desk desk) {
       
		return new DeskMapResponse(
	           desk.getId().value().toString(),
	           null,
	           desk.code().value(),
	           desk.isActive(),
	           null,
	           null,
	           null,
	           desk.getPosX(),
	           desk.getPosY(),
	           desk.getRotation()
	        );
    }
}
