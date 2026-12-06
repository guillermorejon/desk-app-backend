package com.deskapp.backend.office.infrastructure.persistence.entity;

import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "offices")
public class OfficeEntity {

    @Id
    @Column(name = "id", columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(name = "map_svg", columnDefinition = "TEXT")
    private String mapSvg;

    
    public OfficeEntity() {}

    
    public OfficeEntity(UUID id, String name, String location, String mapSvg) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.mapSvg = mapSvg;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getMapSvg() { return mapSvg; }
    public void setMapSvg(String mapSvg) { this.mapSvg = mapSvg; }
}