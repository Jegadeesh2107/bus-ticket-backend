package com.jegadeesh.BusTicketBooking.Controller;

import com.jegadeesh.BusTicketBooking.Model.Seat;
import com.jegadeesh.BusTicketBooking.Service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/seats")
public class SeatController {

    @Autowired
    private SeatService seatService;

    @PostMapping
    public Seat saveSeat(@RequestBody Seat seat){
        return seatService.saveSeat(seat);
    }

    @GetMapping
    public List<Seat> getAllSeat(){
        return seatService.getAllSeat();
    }

    @GetMapping("/{id}")
    public Optional<Seat> getSeatById(@PathVariable Long id){
        return seatService.getSeatById(id);
    }

    @GetMapping("/available/{busId}")
    public List<Seat> getAvailableSeats(@PathVariable Long busId) {
        return seatService.getAvailableSeats(busId);
    }

    @PutMapping("/{id}")
    public Seat updateSeat(@PathVariable Long id,@RequestBody Seat seat){
        return seatService.updateSeat(id,seat);
    }

    @DeleteMapping("/{id}")
    public String deleteSeat(@PathVariable Long id){
        return seatService.deleteSeat(id);
    }
}
