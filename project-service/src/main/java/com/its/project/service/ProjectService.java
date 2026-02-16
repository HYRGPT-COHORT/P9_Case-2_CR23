package com.its.project.service;

import java.util.List;

import com.its.project.dto.IssueDTO;
import com.its.project.dto.ProjectDTO;
import com.its.project.exception.InvalidProjectIdException;
import com.its.project.exception.ProjectNotFoundException;

public interface ProjectService {

	List<ProjectDTO> retrieveAllProjects();

	ProjectDTO getProjectById(Integer projectId) throws ProjectNotFoundException;
	
	ProjectDTO createProject(ProjectDTO projectDTO);
	
	ProjectDTO updateProject(Integer projectId, ProjectDTO projectDTO) throws ProjectNotFoundException,InvalidProjectIdException;
	
	void deleteProject(Integer projectId) throws ProjectNotFoundException;
	
	List<IssueDTO> getIssuesByProjectId(Integer projectId) throws ProjectNotFoundException;
	
	List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException;
	
	List<ProjectDTO> getProjectsByOwnerId(Integer ownerId) throws IllegalArgumentException;
}
