package com.mindglow.mindglow_backend.service;

import com.mindglow.mindglow_backend.dto.request.GoalRequest;
import com.mindglow.mindglow_backend.dto.response.GoalResponse;
import com.mindglow.mindglow_backend.entity.Goal;
import com.mindglow.mindglow_backend.entity.User;
import com.mindglow.mindglow_backend.enums.GoalStatus;
import com.mindglow.mindglow_backend.exception.ResourceNotFoundException;
import com.mindglow.mindglow_backend.mapper.GoalMapper;
import com.mindglow.mindglow_backend.repository.GoalRepository;
import com.mindglow.mindglow_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GoalService {

    private final GoalRepository goalRepository;
    private final UserRepository userRepository;

    public GoalResponse createGoal(String email,
            GoalRequest request) {
    	
    	
    	if (request.getTitle() == null || 
                request.getTitle().isBlank()) {
            throw new IllegalArgumentException(
                    "Goal title is required"
            );
        }


        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Goal goal = Goal.builder()
                .user(user)
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null
                        ? request.getStatus()
                        : GoalStatus.NOT_STARTED)
                .progressPercentage(request.getProgressPercentage() != null
                        ? request.getProgressPercentage()
                        : 0)
                .targetDate(request.getTargetDate())
                .build();

        Goal savedGoal = goalRepository.save(goal);

        return GoalMapper.toResponse(savedGoal);
    }

    public List<GoalResponse> getAllGoals(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        List<Goal> goals = goalRepository
                .findByUserIdOrderByCreatedAtDesc(user.getId());

        return GoalMapper.toResponseList(goals);
    }

    public GoalResponse getGoalById(String email, Long id) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Goal goal = goalRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Goal not found with id: " + id
                ));

        return GoalMapper.toResponse(goal);
    }

    @Transactional
    public GoalResponse updateGoal(String email, Long id,
            GoalRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Goal goal = goalRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Goal not found with id: " + id
                ));

        if (request.getTitle() != null) {
            goal.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            goal.setDescription(request.getDescription());
        }

        if (request.getTargetDate() != null) {
            goal.setTargetDate(request.getTargetDate());
        }

        if (request.getProgressPercentage() != null) {
            goal.setProgressPercentage(
                    request.getProgressPercentage());

            if (request.getProgressPercentage() == 100) {
                goal.setStatus(GoalStatus.COMPLETED);
            }
        }

        if (request.getStatus() != null) {
            goal.setStatus(request.getStatus());
        }

        Goal updatedGoal = goalRepository.save(goal);

        return GoalMapper.toResponse(updatedGoal);
    }

    @Transactional
    public void deleteGoal(String email, Long id) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));

        Goal goal = goalRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Goal not found with id: " + id
                ));

        goalRepository.delete(goal);
    }

    public List<GoalResponse> getGoalsByStatus(Long userId,
            GoalStatus status) {

        List<Goal> goals = goalRepository
                .findByUserIdAndStatusOrderByCreatedAtDesc(
                        userId, status);

        return GoalMapper.toResponseList(goals);
    }

    public long getCompletedGoalsCount(Long userId) {
        return goalRepository.countByUserIdAndStatus(
                userId, GoalStatus.COMPLETED);
    }

    public long getTotalGoalsCount(Long userId) {
        return goalRepository.countByUserId(userId);
    }
}
