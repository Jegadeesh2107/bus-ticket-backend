package com.jegadeesh.BusTicketBooking.Repository;

import com.jegadeesh.BusTicketBooking.Model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findByUserId(Long userId);
}
