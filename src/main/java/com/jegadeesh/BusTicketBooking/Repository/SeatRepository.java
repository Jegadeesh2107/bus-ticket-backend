package com.jegadeesh.BusTicketBooking.Repository;

import com.jegadeesh.BusTicketBooking.Model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat,Long> {

    List<Seat> findByBusIdAndBookedFalse(Long busId);
}
