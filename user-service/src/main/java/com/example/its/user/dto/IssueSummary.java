package com.example.its.user.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDate;

/**
 * Data transfer object containing summary information about an issue.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class IssueSummary {

    private Long id;
    private String summary;
    private String description;
    private String priority;
    private String status;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
    private Long projectId;
    private Long assigneeId;
    private Long createdBy;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private String type;

    /**
     * Creates an empty issue summary.
     */
    public IssueSummary() {
    }

    public Long getId() {
        return id;
    }

    
    public void setId(Long id) {
        this.id = id;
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

   
    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    
    public String getStatus() {
        return status;
    }

    
    public void setStatus(String status) {
        this.status = status;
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

    
    public Long getProjectId() {
        return projectId;
    }

    
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    
    public Long getAssigneeId() {
        return assigneeId;
    }

    
    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    
    public Long getCreatedBy() {
        return createdBy;
    }

    
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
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

   
    public String getType() {
        return type;
    }

    
    public void setType(String type) {
        this.type = type;
    }
}
