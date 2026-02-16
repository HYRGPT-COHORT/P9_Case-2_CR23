package com.its.project.repository;

import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.its.project.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {
	
	// Find projects by owner Id
	List<Project> findByProjectOwnerId(Integer projectOwnerId);
	
	// Find project by project name
	Optional<Project> findByProjectName(String projectName);
}
