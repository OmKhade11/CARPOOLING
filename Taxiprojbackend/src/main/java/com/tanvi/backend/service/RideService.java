package com.tanvi.backend.service;

import com.tanvi.backend.dto.OfferRideRequest;
import com.tanvi.backend.model.Ride;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;



@Service
public class RideService {

    private final UserProfileService userProfileService;
    private final List<Ride> rides = new ArrayList<>();
    private long rideIdCounter = 1;

    public RideService(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    public Ride offerRide(String userEmail, OfferRideRequest request) {

        if (!userProfileService.isVerified(userEmail)) {
            throw new RuntimeException("Complete profile to offer a ride");
        }
        if (request.route == null || request.route.size() < 2) {
            throw new RuntimeException("Route must have at least start and end locations");
        }


        Ride ride = new Ride(rideIdCounter++, userEmail, request);
        rides.add(ride);
        return ride;
    }
    public Ride getRideById(Long rideId) {
        return rides.stream()
                .filter(r -> r.getId().equals(rideId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Ride not found"));
    }

    public void reduceSeats(Ride ride, int seats) {
        if (ride.getAvailableSeats() < seats) {
            throw new RuntimeException("Not enough seats available");
        }
        ride.setAvailableSeats(ride.getAvailableSeats() - seats);
    }

    public List<Ride> searchRides(String pickup, String drop) {

        return rides.stream()
                .filter(ride -> {

                    int pickupIndex = ride.getRouteIndex(pickup);
                    int dropIndex = ride.getRouteIndex(drop);

                    // both locations must exist
                    if (pickupIndex == -1 || dropIndex == -1) {
                        return false;
                    }

                    // pickup must come before drop
                    if (pickupIndex >= dropIndex) {
                        return false;
                    }

                    // seats must be available
                    return ride.getAvailableSeats() > 0;
                })
                .collect(Collectors.toList());
    }

}
