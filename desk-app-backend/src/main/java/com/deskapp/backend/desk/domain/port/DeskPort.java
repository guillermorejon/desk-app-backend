package com.deskapp.backend.desk.domain.port;

import java.util.List;
import java.util.Optional;

import com.deskapp.backend.desk.domain.model.Desk;
import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.shared.domain.OfficeId;


public interface DeskPort {
	
	List<Desk> findByOfficeId(OfficeId officeId);
	 
    Optional<Desk> findById(DeskId id);
    
    Desk save (Desk newDesk);
    
    void deleteById(DeskId id);
    
    Desk updateDesk(Desk updatedDesk);
    
    boolean existsById(DeskId id);
}
