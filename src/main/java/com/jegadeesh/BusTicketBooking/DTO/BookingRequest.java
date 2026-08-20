package com.jegadeesh.BusTicketBooking.DTO;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class BookingRequest {

    private Long userId;

    private Long busId;

    private List<Long> seatIds;

    private LocalDateTime travelDate;


}
