package com.its.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.project.dto.IssueDTO;
import com.its.project.dto.ProjectDTO;
import com.its.project.exception.ProjectNotFoundException;
import com.its.project.service.ProjectService;
import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/v1/projects")
public class ProjectController {
	private final ProjectService projectService;

	public ProjectController(ProjectService projectService) {
		this.projectService = projectService;
	}
	
	/**
	 * 1. retrieves a project by projectId
	 * @param projectId
	 * @throws ProjectNotFoundException
	 */
	@GetMapping("/{projectId}")
	public ResponseEntity<ProjectDTO> getProjectById(@PathVariable Integer projectId) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getProjectById(projectId));
	}
	
	/**
	 *  2. Update details of a specific project by project ID.
	 * @param projectId
	 * @param projectDTO
	 * @throws ProjectNotFoundException
	 */
	@PutMapping("/{projectId}")
	public ResponseEntity<ProjectDTO> updateProject(@PathVariable Integer projectId, @Valid @RequestBody ProjectDTO projectDTO) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.updateProject(projectId, projectDTO));
	}
	
	/**
	 *  3. Delete a specific project by project ID.
	 * @param projectId
	 * @throws ProjectNotFoundException
	 */
	@DeleteMapping("/{projectId}")
	public ResponseEntity<String> deleteProject(@PathVariable Integer projectId) throws ProjectNotFoundException {
		projectService.deleteProject(projectId);
		return ResponseEntity.ok("Project deleted successfully");
	}
	
	/**
	 *  4. Retrieve a list of all projects
	 * @return List of projects
	 */
	@GetMapping
	public ResponseEntity<List<ProjectDTO>> retrieveAllProjects() {
		return ResponseEntity.ok(projectService.retrieveAllProjects());
	}
	
	/**
	 * 5. Create a new project
	 * @param projectDTO
	 */
	@PostMapping
	public ResponseEntity<ProjectDTO> createProject(@Valid @RequestBody ProjectDTO projectDTO) {
		ProjectDTO createdProject = projectService.createProject(projectDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
	}
	

	/**
	 * 6. Retrieve issues within a specific project by project ID. – Inter service communication
	 * @param projectId
	 * @return List of issues
	 * @throws ProjectNotFoundException
	 */
	@GetMapping("/{projectId}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByProjectId(@PathVariable Integer projectId) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
	}
	
	/**
	 * 7. Retrieve issues within a specific project by project name. – Inter service communication
	 * @param projectName
	 * @return List of issues
	 * @throws ProjectNotFoundException
	 */
	@GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByProjectName(@PathVariable String projectName) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
	}
	
	/**
	 *  8. Retrieve projects owned by a specific user by owner ID.
	 * @param ownerId
	 * @return List of projects
	 */
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<ProjectDTO>> getProjectsByOwnerId(@PathVariable Integer ownerId) {
		return ResponseEntity.ok(projectService.getProjectsByOwnerId(ownerId));
	}
}
