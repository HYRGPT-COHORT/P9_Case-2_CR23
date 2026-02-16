package com.its.user.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.its.user.dto.IssueDTO;

@FeignClient(name = "issue-service")
public interface IssueFeign {
	
	/**
	 * Get issues by assignee ID (assigned to)
	 * @param assigneeId
	 */
	@GetMapping("/v1/issues/assignee/{assigneeId}")
	ResponseEntity<List<IssueDTO>> getIssuesByAssigneeId(@PathVariable Integer assigneeId);
}
