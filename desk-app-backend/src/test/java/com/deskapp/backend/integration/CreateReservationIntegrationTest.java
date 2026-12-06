package com.deskapp.backend.integration;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.deskapp.backend.desk.infrastructure.persistence.entity.DeskEntity;
import com.deskapp.backend.desk.infrastructure.persistence.repository.DeskJpaRespository;
import com.deskapp.backend.reservation.infrastructure.persistence.repository.ReservationJpaRepository;
import com.deskapp.backend.shared.domain.security.CurrentUserProvider;
import com.deskapp.backend.user.domain.model.UserId;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CreateReservationIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ReservationJpaRepository reservationRepository;

	@Autowired
	private DeskJpaRespository deskRepository;

	@MockitoBean
	private CurrentUserProvider currentUserProvider;

	private UUID deskId;

	@BeforeEach
	void setup() {

		reservationRepository.deleteAll();
		deskRepository.deleteAll();

		deskId = UUID.randomUUID();

		DeskEntity desk = new DeskEntity(deskId, 1, true, UUID.randomUUID(), 0, 0, 0);

		deskRepository.save(desk);

		when(currentUserProvider.getCurrentUserId())
				.thenReturn(UserId.fromString("11111111-1111-1111-1111-111111111111"));
	}

	@Test
	void shouldCreateReservationSuccessfully() throws Exception {

		String request = """
				{
				    "ownerId": "11111111-1111-1111-1111-111111111111",
				    "deskId": "%s",
				    "date": "%s"
				}
				""".formatted(deskId, LocalDate.now().plusDays(1));

		mockMvc.perform(put("/api/reservations").contentType(MediaType.APPLICATION_JSON).content(request))
				.andExpect(status().isCreated());

	}
}