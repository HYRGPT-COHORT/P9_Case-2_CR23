package com.its.issue.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.issue.dto.ProjectDTO;

@FeignClient(name = "project-service")
public interface ProjectFeign {
	
	// Retrieve details of a specific project by project ID
	@GetMapping("/v1/projects/{projectId}")
	ResponseEntity<ProjectDTO> getProjectById(@PathVariable("projectId") Integer projectId);
}
