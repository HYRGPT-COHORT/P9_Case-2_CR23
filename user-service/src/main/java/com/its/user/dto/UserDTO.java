package com.its.user.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDTO {
	private int userId;
	
	@NotBlank(message = "Role is required")
    @Pattern(
        regexp = "^(PROJECT_OWNER|ASSIGNEE|Project Owner|Assignee)$",
        message = "Role must be PROJECT_OWNER or ASSIGNEE")
	private String role;
	
	@NotBlank(message="Name is required")
	private String name;
	
	@Email(message = "Email is invalid")
	@NotBlank(message="Email is required")
	private String email;
	
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 30, message = "Password must be 6-30 characters")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;
	
    @Pattern(regexp = "^$|^(https?://).+",
            message = "profile_url must start with http:// or https://")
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
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getProfile_url() {
		return profile_url;
	}
	public void setProfile_url(String profile_url) {
		this.profile_url = profile_url;
	}
	public UserDTO(int userId, String role, String name, String email, String password, String profile_url) {
		super();
		this.userId = userId;
		this.role = role;
		this.name = name;
		this.email = email;
		this.password = password;
		this.profile_url = profile_url;
	}
	public UserDTO() {
		super();
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", role=" + role + ", name=" + name + ", email=" + email + ", password="
				+ password + ", profile_url=" + profile_url + "]";
	}

}
