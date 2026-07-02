package com.mindglow.mindglow_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mindglow.mindglow_backend.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
	
	// We wrap User inside Optional because user may or may not be exist in the database
	// we specifically use Optional to avoid NullPointerExceptions
	Optional<User> findByEmail(String email); 
	
	boolean existsByEmail(String email);
	

}
