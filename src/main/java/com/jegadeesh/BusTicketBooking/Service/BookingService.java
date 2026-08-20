package com.jegadeesh.BusTicketBooking.Service;

import com.jegadeesh.BusTicketBooking.DTO.BookingRequest;
import com.jegadeesh.BusTicketBooking.Model.*;
import com.jegadeesh.BusTicketBooking.Repository.BookingRepository;
import com.jegadeesh.BusTicketBooking.Repository.BusRepository;
import com.jegadeesh.BusTicketBooking.Repository.SeatRepository;
import com.jegadeesh.BusTicketBooking.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public Booking saveBooking(Booking booking){
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings(){
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(Long id){
        return bookingRepository.findById(id);
    }

    public Booking bookTicket(BookingRequest request) {

        // Find user
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));


        // Find bus
        Bus bus = busRepository.findById(request.getBusId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));


        // Find selected seats
        List<Seat> seats = seatRepository.findAllById(request.getSeatIds());

        if (seats.size() != request.getSeatIds().size()) {
            throw new RuntimeException("One or more seats not found");
        }


        // Check seats
        for (Seat seat : seats) {

            // Check seat belongs to selected bus
            if (seat.getBus() == null ||
                    !seat.getBus().getId().equals(bus.getId())) {

                throw new RuntimeException(
                        "Seat " + seat.getSeatNumber()
                                + " does not belong to this bus");
            }


            // Check already booked
            if (seat.isBooked()) {

                throw new RuntimeException(
                        "Seat " + seat.getSeatNumber()
                                + " is already booked");
            }
        }


        // Calculate total amount
        double fare = bus.getRoute().getFare();

        double totalAmount = fare * seats.size();


        // Create booking
        Booking booking = new Booking();

        booking.setUser(user);
        booking.setBus(bus);
        booking.setTravelDate(request.getTravelDate());
        booking.setNumberOfSeats(seats.size());
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus(BookingStatus.PENDING);


        // Mark seats as booked
        for (Seat seat : seats) {

            seat.setBooked(true);
            seat.setBooking(booking);
        }


        // Add seats to booking
        booking.setSeats(seats);


        // Save booking
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public Booking cancelBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }

        for (Seat seat : booking.getSeats()) {
            seat.setBooked(false);
            seat.setBooking(null);
            seatRepository.save(seat);
        }

        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    public Booking updateBooking(Long id, Booking bookingDetails) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setTravelDate(bookingDetails.getTravelDate());
        booking.setNumberOfSeats(bookingDetails.getNumberOfSeats());
        booking.setTotalAmount(bookingDetails.getTotalAmount());
        booking.setBookingStatus(bookingDetails.getBookingStatus());

        return bookingRepository.save(booking);
    }

    public String deleteBooking(Long id){
        bookingRepository.deleteById(id);

        return "Booking Deleted Successfully";
    }
}
