package com.jegadeesh.BusTicketBooking.Controller;

import com.jegadeesh.BusTicketBooking.DTO.BookingRequest;
import com.jegadeesh.BusTicketBooking.Model.Booking;
import com.jegadeesh.BusTicketBooking.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public Booking saveBooking(@RequestBody Booking booking){
        return bookingService.saveBooking(booking);
    }

    @PostMapping("/book")
    public Booking bookTicket(@RequestBody BookingRequest request) {
        return bookingService.bookTicket(request);
    }

    @GetMapping
    public List<Booking> getAllBooking(){
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public Optional<Booking> getBookingById(@PathVariable Long id){
        return bookingService.getBookingById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Long userId){
        return bookingService.getBookingsByUser(userId);
    }

    @PutMapping("/{id}/cancel")
    public Booking cancelBooking(@PathVariable Long id){
        return bookingService.cancelBooking(id);
    }

    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking booking){
        return bookingService.updateBooking(id,booking);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id){
        return bookingService.deleteBooking(id);
    }
}
