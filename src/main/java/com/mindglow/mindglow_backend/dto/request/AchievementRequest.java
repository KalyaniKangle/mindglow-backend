package com.mindglow.mindglow_backend.dto.request;

import java.time.LocalDate;

import com.mindglow.mindglow_backend.enums.AchievementCategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AchievementRequest {

	@NotBlank(message="Achievement title is required")
	@Size(max=255,message="Title must not exceed 255 characters")
	private String title;
	
	
	@Size(max=1000 , message="Description must not exceed 1000 characters")
	private String description;
	
	
	@NotNull(message="Achievement category is required")
	private AchievementCategory category;
	
	@NotNull(message="Achievement date is required")
	private LocalDate achievementDate;
}
