package com.jegadeesh.BusTicketBooking.Service;


import com.jegadeesh.BusTicketBooking.DTO.BusSearchResult;
import com.jegadeesh.BusTicketBooking.Model.Bus;
import com.jegadeesh.BusTicketBooking.Model.Route;
import com.jegadeesh.BusTicketBooking.Model.Seat;
import com.jegadeesh.BusTicketBooking.Repository.BusRepository;
import com.jegadeesh.BusTicketBooking.Repository.RouteRepository;
import com.jegadeesh.BusTicketBooking.Repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private RouteRepository routeRepository;

    public Bus assignRoute(Long busId, Long routeId) {

        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found"));

        bus.setRoute(route);
        return busRepository.save(bus);
    }

    public Bus saveBus(Bus bus){
        Bus savedBus = busRepository.save(bus);

        // Auto-generate seats for the bus so admins don't have to add each one by hand
        if (savedBus.getTotalSeats() > 0) {
            List<Seat> seats = new ArrayList<>();
            for (int i = 1; i <= savedBus.getTotalSeats(); i++) {
                Seat seat = new Seat();
                seat.setSeatNumber("S" + i);
                seat.setBooked(false);
                seat.setBus(savedBus);
                seats.add(seat);
            }
            seatRepository.saveAll(seats);
        }

        return savedBus;
    }

    public List<BusSearchResult> searchBuses(String source, String destination) {

        List<Bus> buses = busRepository.findAll();
        List<BusSearchResult> results = new ArrayList<>();

        for (Bus bus : buses) {
            if (bus.getRoute() == null) continue;

            boolean sourceMatches = source == null || source.isBlank()
                    || bus.getRoute().getSource().equalsIgnoreCase(source.trim());
            boolean destinationMatches = destination == null || destination.isBlank()
                    || bus.getRoute().getDestination().equalsIgnoreCase(destination.trim());

            if (sourceMatches && destinationMatches) {
                long availableSeats = seatRepository.findByBusIdAndBookedFalse(bus.getId()).size();

                results.add(new BusSearchResult(
                        bus.getId(),
                        bus.getBusName(),
                        bus.getBusNumber(),
                        bus.getBusType(),
                        bus.getTotalSeats(),
                        (int) availableSeats,
                        bus.getRoute().getId(),
                        bus.getRoute().getSource(),
                        bus.getRoute().getDestination(),
                        bus.getRoute().getDepartureTime(),
                        bus.getRoute().getArrivalTime(),
                        bus.getRoute().getFare()
                ));
            }
        }

        return results;
    }

    public List<Bus> getAllBus(){
        return busRepository.findAll();
    }

    public Optional<Bus> getBusById(Long id){
        return busRepository.findById(id);
    }

    public Bus UpdateBus(Long id,Bus busDetails){

        Bus bus = busRepository.findById(id).orElseThrow(() -> new RuntimeException("Bus Not Found"));

        bus.setBusName(busDetails.getBusName());
        bus.setBusNumber(busDetails.getBusNumber());
        bus.setBusType(busDetails.getBusType());
        bus.setTotalSeats(busDetails.getTotalSeats());

        return busRepository.save(bus);
    }

    public String deleteBus(Long id){
        busRepository.deleteById(id);
        return "Bus Deleted Successfully";
    }
}
