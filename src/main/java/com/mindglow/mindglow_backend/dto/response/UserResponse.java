package com.mindglow.mindglow_backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mindglow.mindglow_backend.enums.AspirantType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private AspirantType aspirantType;
    private String currentGoal;
    private String shortBio;
    private Boolean profileComplete;
    private LocalDateTime createdAt;
}