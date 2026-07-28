package com.mindglow.mindglow_backend.controller;

import com.mindglow.mindglow_backend.dto.request.AchievementRequest;
import com.mindglow.mindglow_backend.dto.response.AchievementResponse;
import com.mindglow.mindglow_backend.dto.response.ApiResponse;
import com.mindglow.mindglow_backend.service.AchievementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@RequiredArgsConstructor
public class AchievementController {

    private final AchievementService achievementService;

    @PostMapping
    public ResponseEntity<ApiResponse<AchievementResponse>> addAchievement(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody AchievementRequest request) {

        String email = userDetails.getUsername();

        AchievementResponse response =
                achievementService.addAchievement(email, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Achievement added successfully",
                        response
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AchievementResponse>>>
            getAllAchievements(
            @AuthenticationPrincipal UserDetails userDetails) {

        String email = userDetails.getUsername();

        List<AchievementResponse> responses =
                achievementService.getAllAchievements(email);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Achievements fetched successfully",
                        responses
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AchievementResponse>>
            getAchievementById(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {

        String email = userDetails.getUsername();

        AchievementResponse response =
                achievementService.getAchievementById(email, id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Achievement fetched successfully",
                        response
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAchievement(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {

        String email = userDetails.getUsername();

        achievementService.deleteAchievement(email, id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Achievement deleted successfully"
                )
        );
    }
}