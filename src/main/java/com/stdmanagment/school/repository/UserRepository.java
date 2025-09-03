package com.stdmanagment.school.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stdmanagment.school.entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{ 
	Optional<User> findByEmail(String email); 
	
    boolean existsByEmail(String email);
    
    Optional<User> findFirstByEmail(String email);
    
    List<User> findByEnabledTrueAndLastLoginAtBefore(LocalDateTime cutoff);
}
