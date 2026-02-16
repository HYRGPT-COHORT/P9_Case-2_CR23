package com.its.issue.service;

import java.util.List;

import com.its.issue.dto.IssueDTO;
import com.its.issue.exception.InvalidIssueIdException;
import com.its.issue.exception.IssueNotFoundException;

public interface IssueService {
	IssueDTO getIssueById(Integer id) throws IssueNotFoundException;

	IssueDTO updateIssue(Integer id, IssueDTO issueDTO) throws InvalidIssueIdException,IssueNotFoundException;

	List<IssueDTO> getAllIssues();

	IssueDTO createIssue(IssueDTO issueDTO) throws InvalidIssueIdException, InvalidIssueIdException;

	List<IssueDTO> getIssuesByProject(Integer projectId) throws InvalidIssueIdException;

	List<IssueDTO> getIssuesByAssigneeId(Integer assigneeId) throws InvalidIssueIdException;

	List<IssueDTO> getIssuesByOwnerId(Integer ownerId) throws InvalidIssueIdException;
}
