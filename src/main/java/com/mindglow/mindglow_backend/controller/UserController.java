package com.mindglow.mindglow_backend.controller;

import com.mindglow.mindglow_backend.dto.request.UpdateProfileRequest;
import com.mindglow.mindglow_backend.dto.response.ApiResponse;
import com.mindglow.mindglow_backend.dto.response.UserResponse;
import com.mindglow.mindglow_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserResponse>> getProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        String email = userDetails.getUsername();

        UserResponse userResponse = userService.getProfile(email);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Profile fetched successfully",
                        userResponse
                )
        );
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<UserResponse>> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateProfileRequest request) {

        String email = userDetails.getUsername();

        UserResponse userResponse =
                userService.updateProfile(email, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Profile updated successfully",
                        userResponse
                )
        );
    }
}