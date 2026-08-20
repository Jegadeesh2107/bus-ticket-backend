package com.jegadeesh.BusTicketBooking.DTO;

import com.jegadeesh.BusTicketBooking.Model.PaymentMethod;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {
    private Long bookingId;
    private PaymentMethod paymentMethod;
}
