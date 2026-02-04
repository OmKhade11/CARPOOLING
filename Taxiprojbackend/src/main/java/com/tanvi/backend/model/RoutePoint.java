package com.tanvi.backend.model;

public class RoutePoint {

    private int order;          // 0 = start, last = destination
    private String location;

    public RoutePoint() {}// free-text or Google Places result

    public RoutePoint(int order, String location) {
        this.order = order;
        this.location = location;
    }

    public int getOrder() {
        return order;
    }

    public String getLocation() {
        return location;
    }
}
