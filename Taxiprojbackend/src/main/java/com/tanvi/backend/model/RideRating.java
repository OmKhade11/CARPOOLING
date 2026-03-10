package com.tanvi.backend.model;

import java.time.LocalDateTime;

public class RideRating {

    private Long id;

    private Long rideId;
    private String driverEmail;
    private String ratedByEmail;

    private int rating;      // 1–5
    private String comment;  // optional

    private LocalDateTime ratedAt;

    public RideRating(
            Long id,
            Long rideId,
            String driverEmail,
            String ratedByEmail,
            int rating,
            String comment
    ) {
        this.id = id;
        this.rideId = rideId;
        this.driverEmail = driverEmail;
        this.ratedByEmail = ratedByEmail;
        this.rating = rating;
        this.comment = comment;
        this.ratedAt = LocalDateTime.now();
    }

    public int getRating() {
        return rating;
    }

    public String getDriverEmail() {
        return driverEmail;
    }

    public Long getRideId() {
        return rideId;
    }

    public String getRatedByEmail() {
        return ratedByEmail;
    }

}

