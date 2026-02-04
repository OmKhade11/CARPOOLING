package com.tanvi.backend.controller;

import com.tanvi.backend.dto.BookRideRequest;
import com.tanvi.backend.model.RideBooking;
import com.tanvi.backend.service.BookRideService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rides")
public class BookRideController {

    private final BookRideService bookRideService;

    public BookRideController(BookRideService bookRideService) {
        this.bookRideService = bookRideService;
    }

    @PostMapping("/{rideId}/book")
    public RideBooking bookRide(
            @PathVariable Long rideId,
            @RequestBody BookRideRequest request,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        return bookRideService.bookRide(rideId, userEmail, request);
    }

}



