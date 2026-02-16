package com.its.project.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service")
public interface UserFeign {
	
	// Retrieve details of a specific user by user ID
	@GetMapping("/v1/users/{userId}")
	ResponseEntity<Object> getUserById(@PathVariable Integer userId);
}
