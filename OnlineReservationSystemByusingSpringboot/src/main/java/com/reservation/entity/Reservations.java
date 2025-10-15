package com.reservation.entity;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reservations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String passengerName;
    private String trainNumber;
    private String classType;
    private LocalDate dateOfJourney;
    private String fromStation;
    private String toStation;
    private String pnrNumber;
}
