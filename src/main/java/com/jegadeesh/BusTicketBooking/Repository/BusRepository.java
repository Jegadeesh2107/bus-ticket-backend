package com.jegadeesh.BusTicketBooking.Repository;

import com.jegadeesh.BusTicketBooking.Model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus,Long> {
}
