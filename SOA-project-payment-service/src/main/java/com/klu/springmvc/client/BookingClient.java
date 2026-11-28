
package com.klu.springmvc.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "SOA-PROJECT-BOOKING-SERVICE")
public interface BookingClient {

    @PutMapping("/bookings/{id}/status")
    void updateBookingStatus(
            @PathVariable("id") Long bookingId,
            @RequestParam("status") String status
    );
}
