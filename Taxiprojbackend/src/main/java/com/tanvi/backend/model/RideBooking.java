package com.tanvi.backend.model;

import java.time.LocalDateTime;

public class RideBooking {

    private Long id;
    private Long rideId;
    private String bookedByEmail;

    private int seatsBooked;
    private String emergencyContactName;
    private String emergencyContactPhone;

    private LocalDateTime bookedAt;

    private String pickupLocation;
    private String dropLocation;


    public RideBooking(
            Long id,
            Long rideId,
            String bookedByEmail,
            int seatsBooked,
            String pickupLocation,
            String dropLocation,
            String emergencyContactName,
            String emergencyContactPhone
    ) {
        this.id = id;
        this.rideId = rideId;
        this.bookedByEmail = bookedByEmail;
        this.seatsBooked = seatsBooked;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactPhone = emergencyContactPhone;
        this.bookedAt = LocalDateTime.now();
    }


    public Long getId() {
        return id;
    }

    public Long getRideId() {
        return rideId;
    }

    public String getBookedByEmail() {
        return bookedByEmail;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }
    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

}
