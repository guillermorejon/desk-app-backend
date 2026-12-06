package com.deskapp.backend.desk.infrastructure.persistence.entity;

import java.util.UUID;

import com.deskapp.backend.desk.domain.model.DeskCode;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table( name = "desk")
public class DeskEntity {
	
    @Id
    @Column(name = "id", columnDefinition = "uuid")
    private UUID id;

    @Column(name = "desk_code", nullable = false)
    private Integer code;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @Column(name = "office_id", columnDefinition = "uuid", nullable = false)
    private UUID officeId;

 
    @Column(name = "pos_x")
    private Integer posX;

    @Column(name = "pos_y")
    private Integer posY;
    
    @Column(name = "rotation")
    private Integer rotation;

    public DeskEntity() {}
    
 
    public DeskEntity(UUID id, Integer code, boolean active, UUID officeId, Integer posX, Integer posY,Integer rotation) {
        this.id = id;
        this.code = code;
        this.active = active;
        this.officeId = officeId;
        this.posX = posX;
        this.posY = posY;
        this.rotation = rotation;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public UUID getOfficeId() {
        return officeId;
    }

    public void setOfficeId(UUID officeId) {
        this.officeId = officeId;
    }
    
  
    public Integer getPosX() {
        return posX;
    }

    public void setPosX(Integer posX) {
        this.posX = posX;
    }

    public Integer getPosY() {
        return posY;
    }

    public void setPosY(Integer posY) {
        this.posY = posY;
    }
    
    public void setRotation(Integer rotation) {
        this.rotation = rotation;
    }
    
    public Integer getRotation() {
    	return rotation;
    }
}