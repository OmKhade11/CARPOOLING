package com.tanvi.backend.service;

import com.tanvi.backend.dto.SubmitVerificationRequest;
import com.tanvi.backend.dto.UpdateProfileRequest;
import com.tanvi.backend.model.VerificationStatus;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import com.tanvi.backend.model.User;
import com.tanvi.backend.security.Role;


@Service
public class UserProfileService {

    // TEMP in-memory storage (will move to PostgreSQL)
    private final Map<String, UserProfileData> profiles = new HashMap<>();

    // ================= PROFILE =================

    public void updateProfile(String email, UpdateProfileRequest request) {

        profiles.putIfAbsent(email, new UserProfileData());
        UserProfileData profile = profiles.get(email);

        // Basic validation
        if (request.age != null && request.age < 18) {
            throw new RuntimeException("User must be at least 18 years old");
        }

        profile.profilePicUrl = request.profilePicUrl;
        profile.fullName = request.fullName;
        profile.phoneNumber = request.phoneNumber;
        profile.gender = request.gender;
        profile.age = request.age;

        profile.isStudent = request.isStudent;
        profile.universityName = request.universityName;
        profile.studentIdFrontUrl = request.studentIdFrontUrl;
        profile.studentIdBackUrl = request.studentIdBackUrl;

        if (profile.verificationStatus == null) {
            profile.verificationStatus = VerificationStatus.NOT_STARTED;
        }
    }

    // ================= VERIFICATION =================

    public void submitVerification(String email, SubmitVerificationRequest request) {

        profiles.putIfAbsent(email, new UserProfileData());
        UserProfileData profile = profiles.get(email);

        profile.aadhaarUrl = request.aadhaarUrl;
        profile.drivingLicenseUrl = request.drivingLicenseUrl;

        profile.verificationStatus = VerificationStatus.PENDING;

        // 🔜 Later: call DigiLocker / Govt API here
    }

    public VerificationStatus getVerificationStatus(String email) {
        UserProfileData profile = profiles.get(email);
        if (profile == null || profile.verificationStatus == null) {
            return VerificationStatus.NOT_STARTED;
        }
        return profile.verificationStatus;
    }

    // ================= USED BY RIDE SERVICE =================

    public boolean isVerified(String email) {
        return getVerificationStatus(email) == VerificationStatus.VERIFIED;
    }

    // ================= INTERNAL DATA CLASS =================

    private static class UserProfileData {
        String profilePicUrl;
        String fullName;
        String phoneNumber;
        String gender;
        Integer age;

        boolean isStudent;
        String universityName;
        String studentIdFrontUrl;
        String studentIdBackUrl;

        String aadhaarUrl;
        String drivingLicenseUrl;

        VerificationStatus verificationStatus;
    }

    public User getUserByEmail(String email) {
        User user = new User();
        user.setEmail(email);
        user.setRole(Role.USER);
        return user;
    }
}
