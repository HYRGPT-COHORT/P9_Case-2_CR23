package com.its.issue.dto;

import java.time.LocalDate;

import com.its.issue.entity.IssuePriority;
import com.its.issue.entity.IssueStatus;
import com.its.issue.entity.IssueType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class IssueDTO {
	private Integer id;
	
	@NotNull(message = "Assignee is required")
	private Integer assignee;
	
	@NotNull(message = "Created by is required")
	private Integer createdBy;
	
	@NotNull(message = "Project is required")
	private Integer project;
	
	private LocalDate createdOn;
	private LocalDate lastUpdated;
	
	@NotBlank(message = "Summary is required")
	@Size(max = 200, message = "Summary must not exceed 200 characters")
	private String summary;
	
	@NotBlank(message = "Description is required")
	@Size(max = 1000, message = "Description must not exceed 1000 characters")
	private String description;
	
	@NotNull(message = "Priority is required")
	private IssuePriority priority;
	
	@NotNull(message = "Status is required")
	private IssueStatus status;
	
	private String sprint;
	
	@Positive(message = "Story point must be positive")
	private Integer storyPoint;
	
	private String tags;
	
	@NotNull(message = "Type is required")
	private IssueType type;

	public IssueDTO(Integer id, Integer assignee, Integer createdBy, Integer project, LocalDate createdOn,
			LocalDate lastUpdated, String summary, String description, IssuePriority priority, IssueStatus status,
			String sprint, Integer storyPoint, String tags, IssueType type) {
		super();
		this.id = id;
		this.assignee = assignee;
		this.createdBy = createdBy;
		this.project = project;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
		this.summary = summary;
		this.description = description;
		this.priority = priority;
		this.status = status;
		this.sprint = sprint;
		this.storyPoint = storyPoint;
		this.tags = tags;
		this.type = type;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getAssignee() {
		return assignee;
	}

	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getProject() {
		return project;
	}

	public void setProject(Integer project) {
		this.project = project;
	}

	public LocalDate getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}

	public LocalDate getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public IssuePriority getPriority() {
		return priority;
	}

	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}

	public IssueStatus getStatus() {
		return status;
	}

	public void setStatus(IssueStatus status) {
		this.status = status;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public Integer getStoryPoint() {
		return storyPoint;
	}

	public void setStoryPoint(Integer storyPoint) {
		this.storyPoint = storyPoint;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}

	public IssueType getType() {
		return type;
	}

	public void setType(IssueType type) {
		this.type = type;
	}

	public IssueDTO() {
		super();
	}

	@Override
	public String toString() {
		return "Issue [id=" + id + ", assignee=" + assignee + ", createdBy=" + createdBy + ", project=" + project
				+ ", createdOn=" + createdOn + ", lastUpdated=" + lastUpdated + ", summary=" + summary
				+ ", description=" + description + ", priority=" + priority + ", status=" + status + ", sprint="
				+ sprint + ", storyPoint=" + storyPoint + ", tags=" + tags + ", type=" + type + "]";
	}

}
