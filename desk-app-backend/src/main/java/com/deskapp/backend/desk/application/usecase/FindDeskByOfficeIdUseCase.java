/*
 * package com.deskapp.backend.desk.application.usecase;
 * 
 * import java.util.List; import java.util.UUID;
 * 
 * import org.springframework.stereotype.Service;
 * 
 * import com.deskapp.backend.desk.domain.model.Desk; import
 * com.deskapp.backend.desk.domain.port.DeskPort; import
 * com.deskapp.backend.shared.domain.OfficeId;
 * 
 * @Service public class FindDeskByOfficeIdUseCase {
 * 
 * private final DeskPort port;
 * 
 * public FindDeskByOfficeIdUseCase(DeskPort port) { this.port = port; }
 * 
 * //TODO validation when office is null public List<Desk> execute(UUID
 * officeId){ OfficeId id = new OfficeId(officeId);
 * 
 * return port.findByOfficeId(id); }
 * 
 * 
 * }
 */