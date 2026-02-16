package com.its.user.dto;

public class LoginRequestDTO {

	private String role;
	private String email;
	private String password;
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "LoginRequestDTO [role=" + role + ", email=" + email + ", password=" + password + "]";
	}
	public LoginRequestDTO(String role, String email, String password) {
		super();
		this.role = role;
		this.email = email;
		this.password = password;
	}
	public LoginRequestDTO() {
		super();
	}


}
