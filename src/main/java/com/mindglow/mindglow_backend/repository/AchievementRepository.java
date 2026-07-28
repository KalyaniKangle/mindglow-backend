package com.mindglow.mindglow_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mindglow.mindglow_backend.entity.Achievement;
import com.mindglow.mindglow_backend.enums.AchievementCategory;

public interface AchievementRepository extends JpaRepository<Achievement,Long>{
	
	List<Achievement> findByUserIdOrderByAchievementDateDesc(Long userId);
	
	List<Achievement> findByUserIdAndCategoryOrderByAchievementDateDesc(Long userId,AchievementCategory category);
	
	Optional<Achievement> findByIdAndUserId(Long id , Long userId);
	
	void deleteByIdAndUserId(Long id , Long userId);
	
	long countByUserId(Long userId);

}
