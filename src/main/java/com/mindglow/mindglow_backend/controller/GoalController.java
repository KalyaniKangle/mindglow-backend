package com.mindglow.mindglow_backend.controller;

import com.mindglow.mindglow_backend.dto.request.GoalRequest;
import com.mindglow.mindglow_backend.dto.response.ApiResponse;
import com.mindglow.mindglow_backend.dto.response.GoalResponse;
import com.mindglow.mindglow_backend.service.GoalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@RequiredArgsConstructor
public class GoalController {

    private final GoalService goalService;

    @PostMapping
    public ResponseEntity<ApiResponse<GoalResponse>> createGoal(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody GoalRequest request) {

        String email = userDetails.getUsername();

        GoalResponse response =
                goalService.createGoal(email, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Goal created successfully",
                        response
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<GoalResponse>>>
            getAllGoals(
            @AuthenticationPrincipal UserDetails userDetails) {

        String email = userDetails.getUsername();

        List<GoalResponse> responses =
                goalService.getAllGoals(email);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Goals fetched successfully",
                        responses
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GoalResponse>> getGoalById(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {

        String email = userDetails.getUsername();

        GoalResponse response =
                goalService.getGoalById(email, id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Goal fetched successfully",
                        response
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<GoalResponse>> updateGoal(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @Valid @RequestBody GoalRequest request) {

        String email = userDetails.getUsername();

        GoalResponse response =
                goalService.updateGoal(email, id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Goal updated successfully",
                        response
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteGoal(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {

        String email = userDetails.getUsername();

        goalService.deleteGoal(email, id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Goal deleted successfully"
                )
        );
    }
}