package com.its.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	
	@Column
	private String role;
	
	@Column
	private String name;
	
	@Column(unique=true)
	private String email;
	
	@Column
	private String password;
	
	@Column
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
	public User(int userId, String role, String name, String email, String password, String profile_url) {
		super();
		this.userId = userId;
		this.role = role;
		this.name = name;
		this.email = email;
		this.password = password;
		this.profile_url = profile_url;
	}
	public User() {
		super();
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", role=" + role + ", name=" + name + ", email=" + email + ", password="
				+ password + ", profile_url=" + profile_url + "]";
	}
	

}
