package com.jegadeesh.BusTicketBooking.Repository;

import com.jegadeesh.BusTicketBooking.Model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
