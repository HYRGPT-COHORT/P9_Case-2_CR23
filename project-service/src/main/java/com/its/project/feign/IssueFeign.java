package com.its.project.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.project.dto.IssueDTO;

@FeignClient(name = "issue-service")
public interface IssueFeign {
	
	/**
	 * retrieves list of issues by project id
	 * @param projectId
	 * @return List of issues
	 */
	@GetMapping("/v1/issues/project/{projectId}")
	public ResponseEntity<List<IssueDTO>> getIssuesByProject(@PathVariable Integer projectId);

}
