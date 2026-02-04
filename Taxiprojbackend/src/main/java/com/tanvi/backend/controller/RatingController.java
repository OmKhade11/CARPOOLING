package com.tanvi.backend.controller;

import com.tanvi.backend.dto.RateRideRequest;
import com.tanvi.backend.service.RatingService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    // User rates a completed ride
    @PostMapping("/ride/{rideId}")
    public String rateRide(
            @PathVariable Long rideId,
            @RequestBody RateRideRequest request,
            Authentication authentication
    ) {
        ratingService.rateRide(
                rideId,
                authentication.getName(),
                request
        );
        return "Ride rated successfully";
    }

    // ⭐ Get driver's average rating
    @GetMapping("/driver/{email}/rating")
    public double getDriverRating(@PathVariable String email) {
        return ratingService.getDriverAverageRating(email);
    }
}
