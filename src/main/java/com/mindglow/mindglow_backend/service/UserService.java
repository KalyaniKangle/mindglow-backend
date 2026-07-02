package com.mindglow.mindglow_backend.service;

import com.mindglow.mindglow_backend.dto.request.UpdateProfileRequest;
import com.mindglow.mindglow_backend.dto.response.UserResponse;
import com.mindglow.mindglow_backend.entity.User;
import com.mindglow.mindglow_backend.exception.ResourceNotFoundException;
import com.mindglow.mindglow_backend.mapper.UserMapper;
import com.mindglow.mindglow_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        return UserMapper.toResponse(user);
    }

    public UserResponse updateProfile(String email,
            UpdateProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        user.setAspirantType(request.getAspirantType());
        user.setCurrentGoal(request.getCurrentGoal());
        user.setShortBio(request.getShortBio());
        user.setProfileComplete(true);

        User updatedUser = userRepository.save(user);

        return UserMapper.toResponse(updatedUser);
    }
}