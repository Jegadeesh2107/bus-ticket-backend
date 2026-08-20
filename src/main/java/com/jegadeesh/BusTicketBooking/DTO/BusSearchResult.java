package com.jegadeesh.BusTicketBooking.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusSearchResult {
    private Long busId;
    private String busName;
    private String busNumber;
    private String busType;
    private int totalSeats;
    private int availableSeats;

    private Long routeId;
    private String source;
    private String destination;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private double fare;
}
