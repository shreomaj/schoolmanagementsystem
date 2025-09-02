package com.stdmanagment.school.dto;

import com.stdmanagment.school.entity.Role;

public class AuthResponseDto {
	  private String token;
	    private String email;
	    private Role role;

	    public AuthResponseDto(String token, String email, Role role) {
	        this.token = token;
	        this.email = email;
	        this.role = role;
	    }

	    public String getToken() {
	        return token;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public Role getRole() {
	        return role;
	    }

}
