package com.example.its.project.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * Represents a project managed by the Project Service.
 */
@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long projectId;

    @NotBlank(message = "Project name is required")
    @Column(name = "project_name", nullable = false, length = 255)
    private String projectName;

    /**
     * This is the ID of a user from the User Service.
     *
     * <p>It is not mapped as a JPA relationship because the User Service
     * owns a separate database.</p>
     */
    @NotNull(message = "Project owner ID is required")
    @Column(name = "project_owner", nullable = false)
    private Long projectOwner;

    @NotNull(message = "Start date is required")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    /**
     * Creates an empty Project entity.
     */
    public Project() {
    }

   
    public Long getProjectId() {
        return projectId;
    }

    
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

   
    public String getProjectName() {
        return projectName;
    }

    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

   
    public Long getProjectOwner() {
        return projectOwner;
    }

   
    public void setProjectOwner(Long projectOwner) {
        this.projectOwner = projectOwner;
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
}
