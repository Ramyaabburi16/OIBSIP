package com.reservation.controller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.reservation.entity.Reservations;
import com.reservation.service.ReservationService;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/book")
    public Reservations bookTicket(@RequestBody Reservations reservation) {
        return reservationService.bookTicket(reservation);
    }

    @GetMapping("/{pnr}")
    public ResponseEntity<Reservations> getReservation(@PathVariable String pnr) {
        return reservationService.getReservation(pnr)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{pnr}")
    public Optional<Reservations> cancelTicket(@PathVariable String pnr) {
        return reservationService.cancelReservation(pnr);
    }
}
