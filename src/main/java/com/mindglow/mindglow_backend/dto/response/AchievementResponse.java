package com.mindglow.mindglow_backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mindglow.mindglow_backend.enums.AchievementCategory;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AchievementResponse {

    private Long id;
    private Long userId;
    private String title;
    private String description;
    private AchievementCategory category;
    private LocalDate achievementDate;
    private LocalDateTime createdAt;
}