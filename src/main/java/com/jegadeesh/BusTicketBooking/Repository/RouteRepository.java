package com.jegadeesh.BusTicketBooking.Repository;

import com.jegadeesh.BusTicketBooking.Model.Route;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route,Long> {
}
