package com.reservation.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.reservation.entity.Reservations;
import com.reservation.repository.ReservationRepository;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    // Book a ticket
    public Reservations bookTicket(Reservations reservation) {
        return reservationRepository.save(reservation);
    }

    // Get reservation by PNR
    public Optional<Reservations> getReservation(String pnr) {
        return reservationRepository.findByPnrNumber(pnr);
    }

    // Cancel reservation
    public Optional<Reservations> cancelReservation(String pnr) {
        Optional<Reservations> res = reservationRepository.findByPnrNumber(pnr);
        res.ifPresent(reservationRepository::delete);
        return res;
    }
}
