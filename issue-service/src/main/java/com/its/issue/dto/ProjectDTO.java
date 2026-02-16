package com.its.issue.dto;

import java.time.LocalDate;

public class ProjectDTO {
	private int projectId;
	
	private String projectName;
	private int projectOwnerId;
    private LocalDate startDate;
    private LocalDate endDate;

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getProjectOwnerId() {
		return projectOwnerId;
	}

	public void setProjectOwnerId(int projectOwnerId) {
		this.projectOwnerId = projectOwnerId;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	@Override
	public String toString() {
		return "Project [projectId=" + projectId + ", projectName=" + projectName + ", projectOwnerId=" + projectOwnerId
				+ ", startDate=" + startDate + ", endDate=" + endDate + "]";
	}

	public ProjectDTO(int projectId, String projectName, int projectOwnerId, LocalDate startDate, LocalDate endDate) {
		super();
		this.projectId = projectId;
		this.projectName = projectName;
		this.projectOwnerId = projectOwnerId;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public ProjectDTO() {
		super();
	}


}

