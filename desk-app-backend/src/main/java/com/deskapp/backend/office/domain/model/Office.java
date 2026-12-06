package com.deskapp.backend.office.domain.model;

import java.util.UUID;

import com.deskapp.backend.shared.domain.OfficeId;

public class Office {
	private OfficeId officeId;
	private String name;
	private String location;
	private String mapSvg;
	
	
	public Office(OfficeId officeId, String name, String location, String mapSvg) {
		this.officeId = officeId;
		this.name = name;
		this.location = location;
		this.mapSvg = mapSvg;
	}


	public OfficeId getId() {
		return officeId;
	}



	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public String getMapSvg() {
		return mapSvg;
	}


	public void setMapSvg(String mapSvg) {
		this.mapSvg = mapSvg;
	}
	
	
	
	
}
