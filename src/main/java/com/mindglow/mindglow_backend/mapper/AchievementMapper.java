package com.mindglow.mindglow_backend.mapper;

import com.mindglow.mindglow_backend.dto.response.AchievementResponse;
import com.mindglow.mindglow_backend.entity.Achievement;

import java.util.List;
import java.util.stream.Collectors;

public class AchievementMapper {

    public static AchievementResponse toResponse(
            Achievement achievement) {

        return AchievementResponse.builder()
                .id(achievement.getId())
                .userId(achievement.getUser().getId())
                .title(achievement.getTitle())
                .description(achievement.getDescription())
                .category(achievement.getCategory())
                .achievementDate(achievement.getAchievementDate())
                .createdAt(achievement.getCreatedAt())
                .build();
    }

    public static List<AchievementResponse> toResponseList(
            List<Achievement> achievements) {

        return achievements.stream()
                .map(AchievementMapper::toResponse)
                .collect(Collectors.toList());
    }

    private AchievementMapper() {
    }
}