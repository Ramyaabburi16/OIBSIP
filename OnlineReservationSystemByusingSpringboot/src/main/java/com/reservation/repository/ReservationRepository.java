package com.reservation.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.reservation.entity.Reservations;

@Repository
public interface ReservationRepository extends JpaRepository<Reservations, Integer> {
    Optional<Reservations> findByPnrNumber(String pnrNumber);
}
