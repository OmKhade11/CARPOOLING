package com.tanvi.backend.model;

import com.tanvi.backend.dto.OfferRideRequest;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Driver (User who offered the ride)
    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    private User driver;

    // Keep email for quick reference (optional but useful)
    private String offeredByEmail;

    // Ordered route points
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "ride_id")
    private List<RoutePoint> route;

    private LocalDateTime rideDateTime;
    private int availableSeats;
    private double pricePerSeat;

    private String vehicleNumber;
    private String vehicleOwnerName;

    @Enumerated(EnumType.STRING)
    private AcType acType;
    private boolean womenOnly;

    private boolean musicAllowed;
    private boolean smokingAllowed;

    @Enumerated(EnumType.STRING)
    private LuggageType luggageType;

    // ⭐ Driver rating (shown in admin + user search)
    private double driverRating;

    // 🚦 Admin / system control
    private boolean active = true;

    // 🔹 Constructors
    public Ride() {}



    public Ride(User driver, OfferRideRequest req) {
        this.driver = driver;
        this.offeredByEmail = driver.getEmail();
        this.route = req.route;
        this.rideDateTime = req.rideDateTime;
        this.availableSeats = req.availableSeats;
        this.pricePerSeat = req.pricePerSeat;
        this.vehicleNumber = req.vehicleNumber;
        this.vehicleOwnerName = req.vehicleOwnerName;
        this.acType = req.acType;
        this.womenOnly = req.womenOnly;
        this.musicAllowed = req.musicAllowed;
        this.smokingAllowed = req.smokingAllowed;
        this.luggageType = req.luggageType;
        this.active = true;
    }

    // 🔹 Getters

    public Long getId() {
        return id;
    }

    public User getDriver() {
        return driver;
    }

    public String getOfferedByEmail() {
        return offeredByEmail;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public double getPricePerSeat() {
        return pricePerSeat;
    }

    public LocalDateTime getRideDateTime() {
        return rideDateTime;
    }

    public double getDriverRating() {
        return driverRating;
    }

    public boolean isActive() {
        return active;
    }
    public boolean isWomenOnly() {
        return womenOnly;
    }
    public boolean isMusicAllowed() {
        return musicAllowed;
    }

    // 🔹 Setters

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void setDriverRating(double driverRating) {
        this.driverRating = driverRating;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // 🔍 Utility (used in search logic)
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
}
