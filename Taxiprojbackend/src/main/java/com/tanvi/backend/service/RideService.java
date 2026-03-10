package com.tanvi.backend.service;

import com.tanvi.backend.dto.OfferRideRequest;
import com.tanvi.backend.model.Ride;
import com.tanvi.backend.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RideService {

    private final UserProfileService userProfileService;
    private final List<Ride> rides = new ArrayList<>();

    public RideService(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    // ================= OFFER RIDE =================

    public Ride offerRide(String userEmail, OfferRideRequest request) {

        // verification check
        if (!userProfileService.isVerified(userEmail)) {
            throw new RuntimeException("Complete profile verification to offer a ride");
        }

        // route validation
        if (request.route == null || request.route.size() < 2) {
            throw new RuntimeException("Route must have at least start and end locations");
        }

        // get driver user object
        User driver = userProfileService.getUserByEmail(userEmail);

        // create ride
        Ride ride = new Ride(driver, request);

        rides.add(ride);
        return ride;
    }

    // ================= GET RIDE =================

    public Ride getRideById(Long rideId) {
        return rides.stream()
                .filter(r -> r.getId().equals(rideId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Ride not found"));
    }

    // ================= SEAT MANAGEMENT =================

    public void reduceSeats(Ride ride, int seats) {
        if (ride.getAvailableSeats() < seats) {
            throw new RuntimeException("Not enough seats available");
        }

        ride.setAvailableSeats(ride.getAvailableSeats() - seats);
    }

    // ================= SEARCH RIDES =================

    public List<Ride> searchRides(
            String pickup,
            String drop,
            Boolean womenOnly,
            Boolean musicAllowed
    ) {

        return rides.stream()
                .filter(ride -> {

                    int pickupIndex = ride.getRouteIndex(pickup);
                    int dropIndex = ride.getRouteIndex(drop);

                    // pickup & drop must exist
                    if (pickupIndex == -1 || dropIndex == -1) {
                        return false;
                    }

                    // pickup must come before drop
                    if (pickupIndex >= dropIndex) {
                        return false;
                    }

                    // seats must be available
                    if (ride.getAvailableSeats() <= 0) {
                        return false;
                    }

                    // women-only filter
                    if (Boolean.TRUE.equals(womenOnly) && !ride.isWomenOnly()) {
                        return false;
                    }

                    // music filter
                    if (musicAllowed != null && ride.isMusicAllowed() != musicAllowed) {
                        return false;
                    }

                    return true;
                })
                .collect(Collectors.toList());
    }
}