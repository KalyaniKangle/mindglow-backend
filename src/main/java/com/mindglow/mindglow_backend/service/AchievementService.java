package com.mindglow.mindglow_backend.service;

import com.mindglow.mindglow_backend.dto.request.AchievementRequest;
import com.mindglow.mindglow_backend.dto.response.AchievementResponse;
import com.mindglow.mindglow_backend.entity.Achievement;
import com.mindglow.mindglow_backend.entity.User;
import com.mindglow.mindglow_backend.exception.ResourceNotFoundException;
import com.mindglow.mindglow_backend.mapper.AchievementMapper;
import com.mindglow.mindglow_backend.repository.AchievementRepository;
import com.mindglow.mindglow_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final UserRepository userRepository;

    public AchievementResponse addAchievement(String email,
            AchievementRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Achievement achievement = Achievement.builder()
                .user(user)
                .title(request.getTitle())
                .description(request.getDescription())
                .category(request.getCategory())
                .achievementDate(request.getAchievementDate())
                .build();

        Achievement savedAchievement =
                achievementRepository.save(achievement);

        return AchievementMapper.toResponse(savedAchievement);
    }

    public List<AchievementResponse> getAllAchievements(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        List<Achievement> achievements =
                achievementRepository
                        .findByUserIdOrderByAchievementDateDesc(
                                user.getId()
                        );

        return AchievementMapper.toResponseList(achievements);
    }

    public AchievementResponse getAchievementById(String email,
            Long id) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Achievement achievement = achievementRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Achievement not found with id: " + id
                ));

        return AchievementMapper.toResponse(achievement);
    }

    @Transactional
    public void deleteAchievement(String email, Long id) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Achievement achievement = achievementRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Achievement not found with id: " + id
                ));

        achievementRepository.delete(achievement);
    }

    public List<AchievementResponse> getAchievementsByUserId(
            Long userId) {

        List<Achievement> achievements =
                achievementRepository
                        .findByUserIdOrderByAchievementDateDesc(
                                userId
                        );

        return AchievementMapper.toResponseList(achievements);
    }
}