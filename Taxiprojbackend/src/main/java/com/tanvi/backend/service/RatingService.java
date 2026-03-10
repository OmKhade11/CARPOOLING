package com.tanvi.backend.service;

import com.tanvi.backend.dto.RateRideRequest;
import com.tanvi.backend.model.Ride;
import com.tanvi.backend.model.RideRating;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RatingService {

    private final RideService rideService;

    private final List<RideRating> ratings = new ArrayList<>();
    private long ratingIdCounter = 1;

    public RatingService(RideService rideService) {
        this.rideService = rideService;
    }

    // User rates a ride
    public void rateRide(
            Long rideId,
            String userEmail,
            RateRideRequest request
    ) {
        boolean alreadyRated = ratings.stream().anyMatch(r ->
                r.getRideId().equals(rideId) &&
                        r.getRatedByEmail().equals(userEmail)
        );

        if (alreadyRated) {
            throw new RuntimeException("You have already rated this ride");
        }

        if (request.rating < 1 || request.rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        Ride ride = rideService.getRideById(rideId);

        ratings.add(new RideRating(
                ratingIdCounter++,
                rideId,
                ride.getOfferedByEmail(),
                userEmail,
                request.rating,
                request.comment
        ));
    }


    // Average rating for driver
    public double getDriverAverageRating(String driverEmail) {
        return ratings.stream()
                .filter(r -> r.getDriverEmail().equals(driverEmail))
                .mapToInt(RideRating::getRating)
                .average()
                .orElse(0.0);
    }
}
