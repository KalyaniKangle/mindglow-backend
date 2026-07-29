package com.mindglow.mindglow_backend.mapper;

import com.mindglow.mindglow_backend.dto.response.GoalResponse;
import com.mindglow.mindglow_backend.entity.Goal;

import java.util.List;
import java.util.stream.Collectors;

public class GoalMapper {

    public static GoalResponse toResponse(Goal goal) {
        return GoalResponse.builder()
                .id(goal.getId())
                .userId(goal.getUser().getId())
                .title(goal.getTitle())
                .description(goal.getDescription())
                .status(goal.getStatus())
                .progressPercentage(goal.getProgressPercentage())
                .targetDate(goal.getTargetDate())
                .createdAt(goal.getCreatedAt())
                .updatedAt(goal.getUpdatedAt())
                .build();
    }

    public static List<GoalResponse> toResponseList(
            List<Goal> goals) {
        return goals.stream()
                .map(GoalMapper::toResponse)
                .collect(Collectors.toList());
    }

    private GoalMapper() {
    }
}