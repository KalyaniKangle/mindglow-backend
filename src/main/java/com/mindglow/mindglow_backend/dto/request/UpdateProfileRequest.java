package com.mindglow.mindglow_backend.dto.request;

import com.mindglow.mindglow_backend.enums.AspirantType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateProfileRequest {

    @NotNull(message = "Aspirant type is required")
    private AspirantType aspirantType;

    @NotBlank(message = "Current goal is required")
    @Size(max = 500, message = "Goal must not exceed 500 characters")
    private String currentGoal;

    @Size(max = 300, message = "Bio must not exceed 300 characters")
    private String shortBio;
}