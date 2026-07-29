package com.mindglow.mindglow_backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mindglow.mindglow_backend.enums.GoalStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GoalResponse {

    private Long id;
    private Long userId;
    private String title;
    private String description;
    private GoalStatus status;
    private Integer progressPercentage;
    private LocalDate targetDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}