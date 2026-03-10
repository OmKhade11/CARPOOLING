package com.tanvi.backend.model;

import com.tanvi.backend.security.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Auth fields
    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Profile fields (Admin UI)
    private String fullName;
    private String phone;
    private String gender;
    private String profilePicUrl;

    // STUDENT / WORKING
    private String passengerType;

    // Admin controls
    private boolean blocked = false;
    private boolean canOfferRide = true;

    // 🔹 Constructors
    public User() {}

    public User(Long id, String email, String password, Role role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // 🔹 Getters & Setters

    public Long getId() {
        return id;
    }
    // 🔹 Setters

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(Role role) {
        this.role = role;
    }

//    public void setBlocked(boolean blocked) {
//        this.blocked = blocked;
//    }
//
//    public void setCanOfferRide(boolean canOfferRide) {
//        this.canOfferRide = canOfferRide;
//    }
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getGender() {
        return gender;
    }

    public String getProfilePicUrl() {
        return profilePicUrl;
    }

    public String getPassengerType() {
        return passengerType;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public boolean isCanOfferRide() {
        return canOfferRide;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public void setCanOfferRide(boolean canOfferRide) {
        this.canOfferRide = canOfferRide;
    }
}
