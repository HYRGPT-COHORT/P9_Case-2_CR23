package com.its.user.dto;

public class UserDetailDTO {
	
	private String role;
	private String name;
	private String profile_url;
	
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
	public String getProfile_url() {
		return profile_url;
	}
	public void setProfile_url(String profile_url) {
		this.profile_url = profile_url;
	}
	@Override
	public String toString() {
		return "UserDetailDTO [role=" + role + ", name=" + name + ", profile_url=" + profile_url + "]";
	}
	public UserDetailDTO(String role, String name, String profile_url) {
		super();
		this.role = role;
		this.name = name;
		this.profile_url = profile_url;
	}
	public UserDetailDTO() {
		super();
	}



}
