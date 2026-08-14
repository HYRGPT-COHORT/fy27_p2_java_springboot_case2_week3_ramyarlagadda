package com.example.its.project.Service;

import com.example.its.project.Repository.ProjectRepository;
import com.example.its.project.client.IssueClient;
import com.example.its.project.dto.IssueSummary;
import com.example.its.project.entity.Project;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * Provides business operations for project management and
 * communication with the Issue Service.
 */
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final IssueClient issueClient;

    /**
     * Creates a ProjectService with the required repository and issue client.
     *
     * @param projectRepository repository used for project database operations
     * @param issueClient client used to retrieve issues from the Issue Service
     */
    public ProjectService(
            ProjectRepository projectRepository,
            IssueClient issueClient
    ) {
        this.projectRepository = projectRepository;
        this.issueClient = issueClient;
    }

    /**
     * Validates and creates a new project.
     *
     * @param project project details to be created
     * @return the saved project
     * @throws ResponseStatusException if the project dates are invalid
     */
    public Project createProject(Project project) {

        validateDates(project);

        /*
         * The ID must be null while creating a new project.
         * Otherwise Hibernate may try to update an existing row.
         */
        project.setProjectId(null);

        return projectRepository.save(project);
    }

    /**
     * Retrieves all projects.
     *
     * @return list of all projects
     */
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    /**
     * Retrieves a project by its unique identifier.
     *
     * @param projectId unique identifier of the project
     * @return requested project
     * @throws ResponseStatusException if the project is not found
     */
    public Project getProjectById(Long projectId) {

        return projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Project not found with ID: " + projectId
                        )
                );
    }

    /**
     * Retrieves projects owned by a specific user.
     *
     * @param ownerId unique identifier of the project owner
     * @return list of projects owned by the user
     */
    public List<Project> getProjectsByOwner(Long ownerId) {
        return projectRepository.findByProjectOwner(ownerId);
    }

    /**
     * Updates an existing project.
     *
     * @param projectId unique identifier of the project to update
     * @param projectRequest updated project details
     * @return updated project
     * @throws ResponseStatusException if the project is not found or the dates
     *         are invalid
     */
    public Project updateProject(
            Long projectId,
            Project projectRequest
    ) {

        validateDates(projectRequest);

        Project existingProject = getProjectById(projectId);

        existingProject.setProjectName(
                projectRequest.getProjectName()
        );

        existingProject.setProjectOwner(
                projectRequest.getProjectOwner()
        );

        existingProject.setStartDate(
                projectRequest.getStartDate()
        );

        existingProject.setEndDate(
                projectRequest.getEndDate()
        );

        return projectRepository.save(existingProject);
    }

    /**
     * Deletes a project by its unique identifier.
     *
     * @param projectId unique identifier of the project to delete
     * @throws ResponseStatusException if the project is not found
     */
    public void deleteProject(Long projectId) {

        if (!projectRepository.existsById(projectId)) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Project not found with ID: " + projectId
            );
        }

        projectRepository.deleteById(projectId);
    }

    /*
     * Endpoint:
     * GET /api/projects/{projectId}/issues
     *
     * This method calls the Issue Service through Feign.
     */

    /**
     * Retrieves issues associated with a project ID.
     *
     * @param projectId unique identifier of the project
     * @return list of issues associated with the project
     * @throws ResponseStatusException if the project is not found, the Issue
     *         Service is unavailable, or the request fails
     */
    public List<IssueSummary> getIssuesByProjectId(Long projectId) {

        /*
         * Check that the project exists before requesting its issues.
         */
        getProjectById(projectId);

        try {

            return issueClient.getIssuesByProjectId(projectId);

        } catch (FeignException.ServiceUnavailable exception) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Issue Service is currently unavailable"
            );

        } catch (FeignException exception) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Unable to retrieve issues from Issue Service"
            );
        }
    }

    /*
     * Endpoint:
     * GET /api/projects/projectName/{projectName}/issues
     *
     * First find the project by name.
     * Then call the Issue Service using the project ID.
     */

    /**
     * Retrieves issues associated with a project name.
     *
     * @param projectName name of the project
     * @return list of issues associated with the project
     * @throws ResponseStatusException if the project is not found or the Issue
     *         Service request fails
     */
    public List<IssueSummary> getIssuesByProjectName(
            String projectName
    ) {

        Project project = projectRepository
                .findByProjectNameIgnoreCase(projectName)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Project not found with name: " + projectName
                        )
                );

        return getIssuesByProjectId(project.getProjectId());
    }

    /**
     * Validates the start and end dates of a project.
     *
     * @param project project whose dates must be validated
     * @throws ResponseStatusException if the end date is before the start date
     */
    private void validateDates(Project project) {

        if (project.getStartDate() != null
                && project.getEndDate() != null
                && project.getEndDate()
                .isBefore(project.getStartDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date cannot be before start date"
            );
        }
    }
}
