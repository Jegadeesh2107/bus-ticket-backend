package com.jegadeesh.BusTicketBooking.Service;

import com.jegadeesh.BusTicketBooking.Model.Seat;
import com.jegadeesh.BusTicketBooking.Repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    public Seat saveSeat(Seat seat){
        return seatRepository.save(seat);
    }

    public List<Seat> getAllSeat(){
        return seatRepository.findAll();
    }

    public Optional<Seat> getSeatById(Long id){
        return seatRepository.findById(id);
    }

    public List<Seat> getAvailableSeats(Long busId) {
        return seatRepository.findByBusIdAndBookedFalse(busId);
    }

    public Seat updateSeat(Long id,Seat seatDetails){

        Seat seat = seatRepository.findById(id).orElseThrow(() -> new RuntimeException("Seat Not found"));

        seat.setSeatNumber(seatDetails.getSeatNumber());
        seat.setBooked(seatDetails.isBooked());

        return seatRepository.save(seat);
    }

    public String deleteSeat(Long id){

        seatRepository.deleteById(id);
        return "Seat Deleted Successfully";
    }

}
