package com.deskapp.backend.reservation.infrastructure.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import com.deskapp.backend.reservation.domain.model.ReservationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservations")
public class ReservationEntity {

	@Id
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id; 
    
    
    @Column(name = "user_id", nullable = false) 
    private UUID userId;
    
    
    @Column(name = "desk_id", nullable = false)
    private UUID deskId;  
    
    @Column(name = "reservation_date", nullable = false)
    private LocalDate reservationDate; 
    
    @Enumerated(EnumType.STRING)
    @Column(name = "reservation_status", nullable = false)
    private ReservationStatus status; 
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "creator_id")
    private UUID creatorId;
    
    
	public ReservationEntity() {}

 
    public ReservationEntity(UUID id, UUID userId, UUID deskId, 
                             LocalDate reservationDate, ReservationStatus status, 
                             LocalDateTime createdAt, UUID creatorId) {
        this.id = id;
        this.userId = userId;
        this.deskId = deskId;
        this.reservationDate = reservationDate;
        this.status = status;
        this.createdAt = createdAt;
        this.creatorId = creatorId;
    }



	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getUserId() {
		return userId;
	}

	public void setUserId(UUID userId) {
		this.userId = userId;
	}

	public UUID getDeskId() {
		return deskId;
	}

	public void setDeskId(UUID deskId) {
		this.deskId = deskId;
	}

	

	public LocalDate getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(LocalDate reservationDate) {
		this.reservationDate = reservationDate;
	}

	public ReservationStatus getStatus() {
		return status;
	}

	public void setStatus(ReservationStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	public UUID getCreatorId() {
		return creatorId;
	}


	public void setCreatorId(UUID creatorId) {
		this.creatorId = creatorId;
	}

	
	
}
