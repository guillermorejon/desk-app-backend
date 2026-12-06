package com.deskapp.backend.reservation.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import com.deskapp.backend.desk.domain.model.DeskId;
import com.deskapp.backend.reservation.domain.model.Reservation;
import com.deskapp.backend.reservation.domain.model.ReservationDate;
import com.deskapp.backend.reservation.domain.model.ReservationId;
import com.deskapp.backend.reservation.domain.model.ReservationStatus;
import com.deskapp.backend.reservation.domain.port.ReservationPort;
import com.deskapp.backend.reservation.domain.port.ReservationQueryPort;
import com.deskapp.backend.reservation.infrastructure.persistence.entity.ReservationEntity;
import com.deskapp.backend.reservation.infrastructure.persistence.mapper.ReservationMapper;
import com.deskapp.backend.reservation.infrastructure.persistence.repository.ReservationJpaRepository;
import com.deskapp.backend.reservation.shared.ReservationMessages;
import com.deskapp.backend.shared.domain.exception.ConflictException;
import com.deskapp.backend.user.domain.model.UserId;

@Repository
public class SQLReservationAdapter
        implements ReservationPort, ReservationQueryPort {

    private static final List<ReservationStatus>
            BLOCKING_STATUSES =
            List.of(
                    ReservationStatus.ACTIVE,
                    ReservationStatus.PENDING
            );


    private final ReservationJpaRepository repo;

    public SQLReservationAdapter(ReservationJpaRepository repo) {
        this.repo = repo;
    }

    /*
    |--------------------------------------------------------------------------
    | WRITE SIDE
    |--------------------------------------------------------------------------
    */

    @Override
    public void save(Reservation reservation) {

        try {

            ReservationEntity entity =
                    ReservationMapper.toEntity(reservation);

            repo.save(entity);

        } catch (DataIntegrityViolationException ex) {

            throw new ConflictException(
            		ReservationMessages.RESERVATION_CONFLICT
            );
        }
    }

    @Override
    public boolean existsByDeskIdAndDate(
            DeskId deskId,
            ReservationDate date
    ) {

        return repo.existsByDeskIdAndReservationDateAndStatusIn(
                deskId.value(),
                date.value(),
                BLOCKING_STATUSES
        );
    }

    @Override
    public boolean existsByUserIdAndDate(
            UserId userId,
            ReservationDate date
    ) {

        return repo.existsByUserIdAndReservationDateAndStatusIn(
                userId.value(),
                date.value(),
                BLOCKING_STATUSES
        );
    }

    @Override
    public Optional<Reservation> findById(ReservationId id) {

        return repo.findById(id.value())
                .map(ReservationMapper::toDomain);
    }

    /*
    |--------------------------------------------------------------------------
    | READ SIDE
    |--------------------------------------------------------------------------
    */

    @Override
    public List<Reservation> findByDate(ReservationDate date) {

        return mapToDomainList(
                repo.findByReservationDate(date.value())
        );
    }

    @Override
    public List<Reservation> findBlockingReservationsByDate(
            ReservationDate date
    ) {

        return mapToDomainList(
                repo.findByReservationDateAndStatusIn(
                        date.value(),
                        BLOCKING_STATUSES
                )
        );
    }

    @Override
    public List<Reservation> findByUserOrCreator(UserId userId) {

        return mapToDomainList(
                repo.findByUserOrCreator(userId.value())
        );
    }


    /*
    |--------------------------------------------------------------------------
    | PRIVATE HELPERS
    |--------------------------------------------------------------------------
    */

    private List<Reservation> mapToDomainList(
            List<ReservationEntity> entities
    ) {

        return entities.stream()
                .map(ReservationMapper::toDomain)
                .toList();
    }
}