package com.its.issue.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.its.issue.dto.IssueDTO;
import com.its.issue.entity.Issue;
import com.its.issue.exception.InvalidIssueDataException;
import com.its.issue.exception.InvalidIssueIdException;
import com.its.issue.exception.IssueNotFoundException;
import com.its.issue.feign.ProjectFeign;
import com.its.issue.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {
	
	private final IssueRepository issueRepository;
	private final ModelMapper modelMapper;
	private final ProjectFeign projectFeign;

	public IssueServiceImpl(IssueRepository issueRepository, ModelMapper modelMapper, ProjectFeign projectFeign) {
		this.issueRepository = issueRepository;
		this.modelMapper = modelMapper;
		this.projectFeign = projectFeign;
	}

	//retrieving issues by id
	@Override
	public IssueDTO getIssueById(Integer id) throws IssueNotFoundException, InvalidIssueDataException{
		if(id==null || id<=0) {
			throw new InvalidIssueDataException("Invalid id for the issue!");
		}
		Issue issue = issueRepository.findById(id)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
		return modelMapper.map(issue, IssueDTO.class);
	}

	//updating issue by issueId
	@Override
	public IssueDTO updateIssue(Integer id, IssueDTO issueDTO) throws InvalidIssueIdException, IssueNotFoundException{
		if(id==null || id<=0) {
			throw new InvalidIssueDataException("Invalid id for the issue!");
		}
		Issue existingIssue = issueRepository.findById(id)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
		
		LocalDate createdOn=existingIssue.getCreatedOn();
		modelMapper.map(issueDTO,existingIssue);
		existingIssue.setLastUpdated(LocalDate.now());
		existingIssue.setId(id);
		existingIssue.setCreatedOn(createdOn);
		
		Issue updatedIssue = issueRepository.save(existingIssue);
		return modelMapper.map(updatedIssue, IssueDTO.class);
	}

	//get all issues 
	@Override
	public List<IssueDTO> getAllIssues() {
		return issueRepository.findAll().stream()
				.map(issue -> modelMapper.map(issue, IssueDTO.class))
				.collect(Collectors.toList());
	}

	//create new issue
	@Override
	public IssueDTO createIssue(IssueDTO issueDTO) throws InvalidIssueIdException{
	    if(issueDTO == null) {
	        throw new InvalidIssueDataException("Issue data cannot be null");
	    }
	    
	    if(issueDTO.getProject() != null && issueDTO.getProject() <= 0) {
	        throw new InvalidIssueIdException("Invalid project id: " + issueDTO.getProject());
	    }
	    
	    // Validate project existence
	    if(issueDTO.getProject() != null && issueDTO.getProject() > 0) {
	        projectFeign.getProjectById(issueDTO.getProject());
	    }
	    
	    Issue issue = modelMapper.map(issueDTO, Issue.class);
	    issue.setId(null); 
	    issue.setCreatedOn(LocalDate.now());
	    issue.setLastUpdated(LocalDate.now());
	    Issue savedIssue = issueRepository.save(issue);
	    return modelMapper.map(savedIssue, IssueDTO.class);
	}

	//get issue by project Id
	@Override
	public List<IssueDTO> getIssuesByProject(Integer projectId) throws InvalidIssueIdException {
		if(projectId == null || projectId <= 0) {
			throw new InvalidIssueIdException("Invalid project id: " + projectId);
		}
		return issueRepository.findByProject(projectId).stream()
				.map(issue -> modelMapper.map(issue, IssueDTO.class))
				.collect(Collectors.toList());
	}

	//get issues by owner Id
	@Override
	public List<IssueDTO> getIssuesByOwnerId(Integer ownerId) throws InvalidIssueIdException{
		if(ownerId == null || ownerId <= 0) {
			throw new InvalidIssueIdException("Invalid owner id: " + ownerId);
		}
		return issueRepository.findByCreatedBy(ownerId).stream()
				.map(issue -> modelMapper.map(issue, IssueDTO.class))
				.collect(Collectors.toList());
	}

	//get issues by assignee id
	@Override
	public List<IssueDTO> getIssuesByAssigneeId(Integer assigneeId) throws InvalidIssueIdException {
		if(assigneeId == null || assigneeId <= 0) {
			throw new InvalidIssueIdException("Invalid assignee id: " + assigneeId);
		}
		return issueRepository.findByAssignee(assigneeId).stream()
				.map(issue -> modelMapper.map(issue, IssueDTO.class))
				.collect(Collectors.toList());
	}


}
