package com.its.issue.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.issue.dto.IssueDTO;
import com.its.issue.service.IssueService;
import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/v1/issues")
public class IssueController {
	private IssueService issueService;

	public IssueController(IssueService issueService) {
		this.issueService = issueService;
	}

	/**
	 *  1. Retrieve details of a specific issue by issue ID.
	 * @param id
	 */
	@GetMapping("/{id}")
	public ResponseEntity<IssueDTO> getIssueById(@PathVariable Integer id) {
		IssueDTO issueDTO = issueService.getIssueById(id);
		return ResponseEntity.ok(issueDTO);
	}

	/**
	 *  2. Update details of a specific issue by issue ID.
	 * @param id
	 * @param issueDTO
	 */
	@PutMapping("/{id}")
	public ResponseEntity<IssueDTO> updateIssue(@PathVariable Integer id, @Valid @RequestBody IssueDTO issueDTO) {
		IssueDTO updatedIssue = issueService.updateIssue(id, issueDTO);
		return ResponseEntity.ok(updatedIssue);
	}

	/**
	 * 3. Retrieve a list of all issues.
	 * @return List of issues
	 */
	@GetMapping
	public ResponseEntity<List<IssueDTO>> getAllIssues() {
		List<IssueDTO> issues = issueService.getAllIssues();
		return ResponseEntity.ok(issues);
	}

	/**
	 *  4. Create a new issue.
	 * @param issueDTO
	 */
	@PostMapping
	public ResponseEntity<IssueDTO> createIssue(@Valid @RequestBody IssueDTO issueDTO) {
		IssueDTO createdIssue = issueService.createIssue(issueDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdIssue);
	}

	
	
	/**
	 *  5. Retrieve issues within a specific project by project ID – Inter service communication
	 * @param projectId
	 */
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<IssueDTO>> getIssuesByProject(@PathVariable Integer projectId) {
		List<IssueDTO> issues = issueService.getIssuesByProject(projectId);
		return ResponseEntity.ok(issues);
	}

	/**
	 *  6. Retrieve issues owned by a specific user by owner ID – Inter service communication
	 * @param ownerId
	 */
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<IssueDTO>> getIssuesByOwnerId(@PathVariable Integer ownerId) {
		List<IssueDTO> issues = issueService.getIssuesByOwnerId(ownerId);
		return ResponseEntity.ok(issues);
	}

	/**
	 *  7. Retrieve issues assigned to a specific user by assignee ID – Inter service communication
	 * @param assigneeId
	 */
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<IssueDTO>> getIssuesByAssigneeId(@PathVariable Integer assigneeId) {
		List<IssueDTO> issues = issueService.getIssuesByAssigneeId(assigneeId);
		return ResponseEntity.ok(issues);
	}
}
