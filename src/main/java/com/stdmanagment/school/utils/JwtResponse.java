package com.stdmanagment.school.utils;

public class JwtResponse {
	private String token;
	private String newRefreshToken;


	public JwtResponse(String token, String newRefreshToken) {
	super();
	this.token = token;
	this.newRefreshToken = newRefreshToken;
}

	public String getToken() {
		return token;
	}


	public void setToken(String token) {
		this.token = token;
	}


	public String getNewRefreshToken() {
		return newRefreshToken;
	}


	public void setNewRefreshToken(String newRefreshToken) {
		this.newRefreshToken = newRefreshToken;
	}
	
	


}
