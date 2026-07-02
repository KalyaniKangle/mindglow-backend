package com.mindglow.mindglow_backend.mapper;

import com.mindglow.mindglow_backend.dto.response.UserResponse;
import com.mindglow.mindglow_backend.entity.User;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .aspirantType(user.getAspirantType())
                .currentGoal(user.getCurrentGoal())
                .shortBio(user.getShortBio())
                .profileComplete(user.getProfileComplete())
                .createdAt(user.getCreatedAt())
                .build();
    }

    private UserMapper() {
    }
}