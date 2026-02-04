package com.tanvi.backend.controller;

import com.tanvi.backend.dto.OfferRideRequest;
import com.tanvi.backend.model.Ride;
import com.tanvi.backend.service.RideService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rides")
public class OfferRideController {

    private final RideService rideService;

    public OfferRideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping("/offer")
    public Ride offerRide(
            @RequestBody OfferRideRequest request,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        return rideService.offerRide(userEmail, request);
    }
}
