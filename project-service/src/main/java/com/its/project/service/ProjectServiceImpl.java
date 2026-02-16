package com.its.project.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.its.project.dto.IssueDTO;
import com.its.project.dto.ProjectDTO;
import com.its.project.entity.Project;
import com.its.project.exception.InvalidProjectIdException;
import com.its.project.exception.ProjectNotFoundException;
import com.its.project.feign.IssueFeign;
import com.its.project.feign.UserFeign;
import com.its.project.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {
	private final ProjectRepository projectRepository;
	private final IssueFeign issueFeign;
	private final UserFeign userFeign;
	private final ModelMapper modelMapper;

	public ProjectServiceImpl(ProjectRepository projectRepository, IssueFeign issueFeign, UserFeign userFeign,
			ModelMapper modelMapper) {
		this.projectRepository = projectRepository;
		this.issueFeign = issueFeign;
		this.userFeign = userFeign;
		this.modelMapper = modelMapper;
	}

	// retrieves all projects
	@Override
	public List<ProjectDTO> retrieveAllProjects() {
		List<Project> projects = projectRepository.findAll();
		return projects.stream().map(project -> modelMapper.map(project, ProjectDTO.class))
				.collect(Collectors.toList());
	}

	// get project by project Id
	@Override
	public ProjectDTO getProjectById(Integer projectId) throws ProjectNotFoundException {
		if (projectId == null || projectId <= 0) {
			throw new InvalidProjectIdException("Invalid project id: " + projectId);
		}
		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));
		return modelMapper.map(project, ProjectDTO.class);
	}

	// create a new project
	@Override
	public ProjectDTO createProject(ProjectDTO projectDTO) throws InvalidProjectIdException {
		// Validate project owner Id
		if (projectDTO.getProjectOwnerId() != 0 && projectDTO.getProjectOwnerId() <= 0) {
			throw new InvalidProjectIdException("Invalid project owner id: " + projectDTO.getProjectOwnerId());
		}

		// Validate that the project owner exists
		if (projectDTO.getProjectOwnerId() != 0 && projectDTO.getProjectOwnerId() > 0) {
			try {
				userFeign.getUserById(projectDTO.getProjectOwnerId());
			} catch (Exception e) {
				throw new IllegalArgumentException(
						"Project owner with id " + projectDTO.getProjectOwnerId() + " does not exist");
			}
		}

		Project project = modelMapper.map(projectDTO, Project.class);
		project.setProjectId(0);
		Project savedProject = projectRepository.save(project);
		return modelMapper.map(savedProject, ProjectDTO.class);
	}

	// updating a project by project id
	@Override
	public ProjectDTO updateProject(Integer projectId, ProjectDTO projectDTO)
			throws ProjectNotFoundException, InvalidProjectIdException {
		if (projectId == null || projectId <= 0) {
			throw new InvalidProjectIdException("Invalid project id: " + projectId);
		}
		Project existingProject = projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));

		modelMapper.map(projectDTO, existingProject);

		Project updatedProject = projectRepository.save(existingProject);
		return modelMapper.map(updatedProject, ProjectDTO.class);
	}

	// deleting project by projectId
	@Override
	public void deleteProject(Integer projectId) throws ProjectNotFoundException {
		if (projectId == null || projectId <= 0) {
			throw new InvalidProjectIdException("Invalid project id: " + projectId);
		}
		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));
		projectRepository.delete(project);
	}

	// get issues by project Id
	@Override
	public List<IssueDTO> getIssuesByProjectId(Integer projectId) throws ProjectNotFoundException {
		if (projectId == null || projectId <= 0) {
			throw new InvalidProjectIdException("Invalid project id: " + projectId);
		}
		// Verify project exists
		if (!projectRepository.existsById(projectId)) {
			throw new ProjectNotFoundException("Project not found with id: " + projectId);
		}
		// Make interservice call to issue-service
		return issueFeign.getIssuesByProject(projectId).getBody();
	}

	// get issues by project name
	@Override
	public List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException {
		// Find project by name
		Project project = projectRepository.findByProjectName(projectName)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with name: " + projectName));
		// Make inter-service call to issue service using project ID
		return issueFeign.getIssuesByProject(project.getProjectId()).getBody();
	}

	// get list of projects by owner Id
	@Override
	public List<ProjectDTO> getProjectsByOwnerId(Integer ownerId) throws IllegalArgumentException {
		if (ownerId == null || ownerId <= 0) {
			throw new IllegalArgumentException("Invalid owner id: " + ownerId);
		}
		List<Project> projects = projectRepository.findByProjectOwnerId(ownerId);
		return projects.stream().map(project -> modelMapper.map(project, ProjectDTO.class))
				.collect(Collectors.toList());
	}
}