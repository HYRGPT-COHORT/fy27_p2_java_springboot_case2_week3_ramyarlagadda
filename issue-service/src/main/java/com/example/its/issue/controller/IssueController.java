package com.example.its.issue.controller;

import com.example.its.issue.entity.Issue;
import com.example.its.issue.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for creating, retrieving, updating, and filtering issues.
 */
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    /**
     * Creates an IssueController with the required issue service.
     *
     * @param issueService service used to perform issue operations
     */
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    /**
     * Creates a new issue.
     */
    @PostMapping
    public ResponseEntity<Issue> createIssue(
            @Valid @RequestBody Issue issue) {

        Issue savedIssue = issueService.createIssue(issue);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedIssue);
    }

    /**
     * Retrieves all issues.
     *
     * @return response containing all issues
     */
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    /**Retrieves an issue by its unique identifier.*/
    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(
            @PathVariable Long id) {

        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    /**
     * Updates an existing issue.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Issue> updateIssue(
            @PathVariable Long id,
            @Valid @RequestBody Issue issue) {

        return ResponseEntity.ok(
                issueService.updateIssue(id, issue)
        );
    }

    /**
     * Retrieves issues associated with a project.
     */
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProject(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                issueService.getIssuesByProject(projectId)
        );
    }

    /**
     * Retrieves issues owned by a user.
     *
     * @param ownerId unique identifier of the issue owner
     * @return response containing the user's issues
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Issue>> getIssuesByOwner(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(
                issueService.getIssuesByOwner(ownerId)
        );
    }

    /**
     * Retrieves issues assigned to a user.
     *
     * @param assigneeId unique identifier of the assigned user
     * @return response containing the user's assigned issues
     */
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<Issue>> getIssuesByAssignee(
            @PathVariable Long assigneeId) {

        return ResponseEntity.ok(
                issueService.getIssuesByAssignee(assigneeId)
        );
    }
}
