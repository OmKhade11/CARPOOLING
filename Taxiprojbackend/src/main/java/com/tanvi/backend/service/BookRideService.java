package com.tanvi.backend.service;

import com.tanvi.backend.dto.BookRideRequest;
import com.tanvi.backend.model.Ride;
import com.tanvi.backend.model.RideBooking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookRideService {

    private final RideService rideService;
    private final List<RideBooking> bookings = new ArrayList<>();
    private long bookingIdCounter = 1;

    public BookRideService(RideService rideService) {
        this.rideService = rideService;
    }

    public RideBooking bookRide(
            Long rideId,
            String userEmail,
            BookRideRequest request
    ) {
        Ride ride = rideService.getRideById(rideId);

        int pickupIndex = ride.getRouteIndex(request.pickupLocation);
        int dropIndex = ride.getRouteIndex(request.dropLocation);

        if (pickupIndex == -1 || dropIndex == -1) {
            throw new RuntimeException("Pickup or drop location not part of route");
        }

        if (pickupIndex >= dropIndex) {
            throw new RuntimeException("Invalid pickup/drop order");
        }

        rideService.reduceSeats(ride, request.seatsBooked);

        RideBooking booking = new RideBooking(
                bookingIdCounter++,
                rideId,
                userEmail,
                request.seatsBooked,
                request.pickupLocation,
                request.dropLocation,
                request.emergencyContactName,
                request.emergencyContactPhone
        );

        bookings.add(booking);
        return booking;
    }


}
