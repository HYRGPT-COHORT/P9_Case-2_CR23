package com.its.issue.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.issue.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue,Integer>{
	//find issues by project Id
	List<Issue> findByProject(Integer projectId);
	
	//find issues by owner id
	List<Issue> findByCreatedBy(Integer ownerId);
	
	//find issue by assignee id
	List<Issue> findByAssignee(Integer assigneeId);
}
