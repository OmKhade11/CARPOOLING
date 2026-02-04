package com.tanvi.backend.model;

import com.tanvi.backend.dto.OfferRideRequest;
import java.time.LocalDateTime;
import java.util.List;

public class Ride {

    private Long id;
    private String offeredByEmail;

    private List<RoutePoint> route;   // ordered route points


    private LocalDateTime rideDateTime;
    private int availableSeats;
    private double pricePerSeat;

    private String vehicleNumber;
    private String vehicleOwnerName;

    private AcType acType;
    private boolean musicAllowed;
    private boolean smokingAllowed;
    private LuggageType luggageType;

    private VehicleType vehicleType;
    private double driverRating;



    public Ride(Long id, String offeredByEmail, OfferRideRequest req) {
        this.id = id;
        this.offeredByEmail = offeredByEmail;
        this.route = req.route;

        this.rideDateTime = req.rideDateTime;
        this.availableSeats = req.availableSeats;
        this.pricePerSeat = req.pricePerSeat;
        this.vehicleNumber = req.vehicleNumber;
        this.vehicleOwnerName = req.vehicleOwnerName;
        this.acType = req.acType;
        this.musicAllowed = req.musicAllowed;
        this.smokingAllowed = req.smokingAllowed;
        this.luggageType = req.luggageType;
    }

    public Long getId() {
        return id;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public int getRouteIndex(String location) {
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).getLocation()
                    .toLowerCase()
                    .contains(location.toLowerCase())) {
                return i;
            }
        }
        return -1;
    }

    public double getDriverRating() {
        return driverRating;
    }

    public void setDriverRating(double driverRating) {
        this.driverRating = driverRating;
    }



}
