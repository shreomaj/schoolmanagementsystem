package com.stdmanagment.school.utils;

public class RefreshTokenRequest {
	private String refreshtoken;

	public RefreshTokenRequest(String refreshtoken) {
		super();
		this.refreshtoken = refreshtoken;
	}
	public RefreshTokenRequest() {
    }
	
	public String getRefreshtoken() {
		return refreshtoken;
	}

	public void setRefreshtoken(String refreshtoken) {
		this.refreshtoken = refreshtoken;
	}



}
