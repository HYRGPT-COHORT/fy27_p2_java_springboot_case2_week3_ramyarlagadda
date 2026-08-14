package com.example.its.project.Controller;

import com.example.its.project.Service.ProjectService;
import com.example.its.project.dto.IssueSummary;
import com.example.its.project.entity.Project;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller that provides project management operations.
 *
 * <p>Handles project creation, retrieval, updating, deletion,
 * owner-based searches, and issue lookups.</p>
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    /**
     * Creates a ProjectController with the required project service.
     */
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * Retrieves issues associated with a project ID.
     */
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<IssueSummary>> getIssuesByProjectId(
            @PathVariable("projectId") Long projectId
    ) {
        return ResponseEntity.ok(
                projectService.getIssuesByProjectId(projectId)
        );
    }

    /**
     * Retrieves issues associated with a project name.
     */
    @GetMapping("/projectName/{projectName}/issues")
    public ResponseEntity<List<IssueSummary>> getIssuesByProjectName(
            @PathVariable("projectName") String projectName
    ) {
        return ResponseEntity.ok(
                projectService.getIssuesByProjectName(projectName)
        );
    }

    /**
     * Retrieves a project by its unique identifier.
     */
    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectById(
            @PathVariable("projectId") Long projectId
    ) {
        return ResponseEntity.ok(
                projectService.getProjectById(projectId)
        );
    }

    /**
     * Updates an existing project.
     */
    @PutMapping("/{projectId}")
    public ResponseEntity<Project> updateProject(
            @PathVariable("projectId") Long projectId,
            @RequestBody Project project
    ) {
        return ResponseEntity.ok(
                projectService.updateProject(projectId, project)
        );
    }

    /**
     * Deletes a project by its unique identifier.
     */
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable("projectId") Long projectId
    ) {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Retrieves all projects.
     */
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(
                projectService.getAllProjects()
        );
    }

    /**
     * Creates a new project.

     */
    @PostMapping
    public ResponseEntity<Project> createProject(
            @RequestBody Project project
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(projectService.createProject(project));
    }

    /**
     * Retrieves projects owned by a specific user.
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Project>> getProjectsByOwner(
            @PathVariable("ownerId") Long ownerId
    ) {
        return ResponseEntity.ok(
                projectService.getProjectsByOwner(ownerId)
        );
    }
}
