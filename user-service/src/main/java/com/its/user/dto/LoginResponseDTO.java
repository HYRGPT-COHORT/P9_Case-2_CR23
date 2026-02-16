package com.its.user.dto;

public class LoginResponseDTO {

	private int userId;

	private String role;

	private String name;

	private String email;

	private String profile_url;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getProfile_url() {
		return profile_url;
	}

	public void setProfile_url(String profile_url) {
		this.profile_url = profile_url;
	}

	@Override
	public String toString() {
		return "LoginResponseDTO [userId=" + userId + ", role=" + role + ", name=" + name + ", email=" + email
				+ ", profile_url=" + profile_url + "]";
	}

	public LoginResponseDTO(int userId, String role, String name, String email, String profile_url) {
		super();
		this.userId = userId;
		this.role = role;
		this.name = name;
		this.email = email;
		this.profile_url = profile_url;
	}

	public LoginResponseDTO() {
		super();
	}
	
}
