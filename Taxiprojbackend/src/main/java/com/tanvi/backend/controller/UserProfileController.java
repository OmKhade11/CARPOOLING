package com.tanvi.backend.controller;

import com.tanvi.backend.dto.SubmitVerificationRequest;
import com.tanvi.backend.dto.UpdateProfileRequest;
import com.tanvi.backend.model.VerificationStatus;
import com.tanvi.backend.service.UserProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @PutMapping("/update")
    public String updateProfile(
            @RequestBody UpdateProfileRequest request,
            Authentication authentication
    ) {
        userProfileService.updateProfile(authentication.getName(), request);
        return "Profile updated";
    }

    @PostMapping("/verification/submit")
    public String submitVerification(
            @RequestBody SubmitVerificationRequest request,
            Authentication authentication
    ) {
        userProfileService.submitVerification(authentication.getName(), request);
        return "Verification submitted";
    }

    @GetMapping("/verification/status")
    public VerificationStatus getVerificationStatus(Authentication authentication) {
        return userProfileService.getVerificationStatus(authentication.getName());
    }
}
