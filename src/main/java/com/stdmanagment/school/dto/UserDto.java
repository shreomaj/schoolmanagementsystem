package com.stdmanagment.school.dto;

import java.time.LocalDateTime;

import com.stdmanagment.school.entity.Role;

public class UserDto {
	
	 private Long id;
	 private String email;
	 private Role role;
	 private boolean enabled;
	 private LocalDateTime createdAt;
	 
	 
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public UserDto(Long id, String email, Role role, boolean enabled, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.email = email;
		this.role = role;
		this.enabled = enabled;
		this.createdAt = createdAt;
	}
	public UserDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	 
	 

}
