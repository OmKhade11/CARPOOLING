package com.tanvi.backend.dto;

import com.tanvi.backend.model.AcType;
import com.tanvi.backend.model.LuggageType;
import com.tanvi.backend.model.RoutePoint;

import java.time.LocalDateTime;
import java.util.List;

public class OfferRideRequest {

    public List<RoutePoint> route;
    public LocalDateTime rideDateTime;
    public int availableSeats;
    public double pricePerSeat;

    public String vehicleNumber;
    public String vehicleOwnerName;

    public AcType acType;
    public boolean musicAllowed;
    public boolean smokingAllowed;
    public LuggageType luggageType;
    public boolean womenOnly;     // ✅ NEW

}
