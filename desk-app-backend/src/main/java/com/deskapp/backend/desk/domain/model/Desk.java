package com.deskapp.backend.desk.domain.model;

import java.util.Objects;
import java.util.UUID;

import com.deskapp.backend.shared.domain.OfficeId;
import com.deskapp.backend.shared.domain.exception.BusinessException;

public class Desk {
    
    private DeskId id; 
    private DeskCode code; 
    private boolean active;
    private final OfficeId officeId; 
    
   
    private Integer posX;
    private Integer posY;
    private Integer rotation = 0; 
 
    public Desk(DeskId id, DeskCode code, boolean active, OfficeId officeId, Integer posX, Integer posY, Integer rotation) {
        this.id = id;
        this.code = code;
        this.officeId = Objects.requireNonNull(officeId, "El ID de la oficina es obligatorio");
        this.active = active;
        this.posX = posX;
        this.posY = posY;
        this.rotation = rotation;
    }


    public static Desk create(DeskCode code, OfficeId officeId,boolean active,Integer posX,Integer posY,Integer rotation) {
        return new Desk(
            new DeskId(UUID.randomUUID()),
            code,
            active,
            officeId,
            posX,
            posY,
            rotation
        );
    }
    

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    public void updateCode(DeskCode newCode) {
        this.code = Objects.requireNonNull(newCode, "El nuevo código no puede ser nulo");
    }

  
    public void updateCoordinates(Integer posX, Integer posY) {
        this.posX = posX;
        this.posY = posY;
    }
    
    public void ensureIsActive() {
        if (!this.active) {
            throw new BusinessException("Desk is not active");
        }
    }

   
    
    public DeskId getId() {
        return id;
    }
    
    public void setId(DeskId id) {
    	this.id = id;
    }

    public DeskCode code() {
        return code;
    }

    public boolean isActive() {
        return active;
    }

    public OfficeId getOfficeId() {
        return officeId;
    }

  
    public Integer getPosX() {
        return posX;
    }

    public Integer getPosY() {
        return posY;
    }
    
    public Integer getRotation() {
    	return rotation;
    }
}