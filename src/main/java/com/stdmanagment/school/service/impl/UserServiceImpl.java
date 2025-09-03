package com.stdmanagment.school.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.stdmanagment.school.dto.UserDto;
import com.stdmanagment.school.dto.UserRegistrationDTO;
import com.stdmanagment.school.entity.Role;
import com.stdmanagment.school.entity.User;
import com.stdmanagment.school.event.UserRegisteredEvent;
import com.stdmanagment.school.repository.UserRepository;
import com.stdmanagment.school.service.UserService;

import jakarta.transaction.Transactional;
@Service
@Transactional
public class UserServiceImpl implements UserService{
	
	private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher eventPublisher;

   
    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder,
			ApplicationEventPublisher eventPublisher) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.eventPublisher = eventPublisher;
	}

	private UserDto mapToDto(User user) {
        return new UserDto(user.getId(),
                user.getEmail(),
                user.getRole(),
                user.isEnabled(),
                user.getCreatedAt()
        );
    }

	@Override
	@CacheEvict(value = {"users", "users_list"}, allEntries = true)
	public UserDto createUser(String email, String password, Role role) {
		if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists!");
        }
		User user=new User();
		 user.setEmail(email);
	        user.setPasswordHash(passwordEncoder.encode(password));
	        user.setRole(role);
	        user.setEnabled(true);

	        return mapToDto(userRepository.save(user));
	}

	@Override
	@Cacheable(value = "users", key = "#id")
	public UserDto getUserById(Long id) {
		return userRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("User not found"));
	}

	@Override
	public UserDto getUserByEmail(String email) {
		return userRepository.findByEmail(email)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("User not found"));
	}

	@Override
	@Cacheable(value = "users_list")
	public List<UserDto> getAllUsers() {
		return userRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
	}

	@Override
	@CacheEvict(value = {"users", "users_list"}, allEntries = true)
	public void disableUser(Long id) {
		 User user = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        user.setEnabled(false);
	        userRepository.save(user);
	}

	@Override
	@CacheEvict(value = {"users", "users_list"}, allEntries = true)
	public UserDto registerUser(UserRegistrationDTO dto)
	{
	    if (userRepository.existsByEmail(dto.getEmail())) {
	        throw new RuntimeException("Email already exists!");
	    }

	    User user = new User();
	    user.setEmail(dto.getEmail());
	    user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
	    user.setRole(dto.getRole() != null ? dto.getRole() : Role.STUDENT);
	    user.setEnabled(true);
	    user.setCreatedAt(LocalDateTime.now());
	    user.setLastLoginAt(LocalDateTime.now());
	    userRepository.save(user);
	    
	    eventPublisher.publishEvent(new UserRegisteredEvent(user));

        return new UserDto(user.getId(), user.getEmail(), user.getRole(), true, user.getCreatedAt());
	}

	 @Override
	    public List<UserDto> getInactiveUsers(LocalDateTime cutoff) {
	        return userRepository.findByEnabledTrueAndLastLoginAtBefore(cutoff)
	                .stream()
	                .map(this::mapToDto)
	                .collect(Collectors.toList());
	    }

	 @Override
	 public void disableInactiveUsers(LocalDateTime cutoff) {
	     List<User> inactiveUsers = userRepository.findByEnabledTrueAndLastLoginAtBefore(cutoff);
	     inactiveUsers.forEach(user -> user.setEnabled(false));
	     userRepository.saveAll(inactiveUsers);
	 }


}
