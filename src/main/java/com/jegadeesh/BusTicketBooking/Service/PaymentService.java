package com.jegadeesh.BusTicketBooking.Service;

import com.jegadeesh.BusTicketBooking.DTO.PaymentRequest;
import com.jegadeesh.BusTicketBooking.Model.Booking;
import com.jegadeesh.BusTicketBooking.Model.BookingStatus;
import com.jegadeesh.BusTicketBooking.Model.Payment;
import com.jegadeesh.BusTicketBooking.Model.PaymentStatus;
import com.jegadeesh.BusTicketBooking.Repository.BookingRepository;
import com.jegadeesh.BusTicketBooking.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public Payment savePayment(Payment payment){
        return paymentRepository.save(payment);
    }

    // Pays for a booking: creates the Payment row, marks it SUCCESS,
    // and flips the linked Booking to CONFIRMED in one step.
    public Payment pay(PaymentRequest request) {

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getBookingStatus() == BookingStatus.CONFIRMED) {
            throw new RuntimeException("This booking is already paid for");
        }

        Payment payment = new Payment();
        payment.setAmount(booking.getTotalAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        payment.setBooking(booking);

        Payment savedPayment = paymentRepository.save(payment);

        booking.setBookingStatus(BookingStatus.CONFIRMED);
        booking.setPayment(savedPayment);
        bookingRepository.save(booking);

        return savedPayment;
    }

    public List<Payment> getAllPayment(){
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(Long id){
        return paymentRepository.findById(id);
    }

    public Payment updatePayment(Long id, Payment paymentDetails) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setAmount(paymentDetails.getAmount());
        payment.setPaymentMethod(paymentDetails.getPaymentMethod());
        payment.setPaymentStatus(paymentDetails.getPaymentStatus());

        return paymentRepository.save(payment);
    }

    public String deletePayment(Long id){
        paymentRepository.deleteById(id);

        return "Payment Deleted SuccessFully";
    }
}
