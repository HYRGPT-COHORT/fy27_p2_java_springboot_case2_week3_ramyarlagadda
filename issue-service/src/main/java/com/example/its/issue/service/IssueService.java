package com.example.its.issue.service;

import com.example.its.issue.entity.Issue;
import com.example.its.issue.repository.IssueRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
/** Provides business operations for managing issues. */
@Service
public class IssueService {

    private final IssueRepository issueRepository;

    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    public Issue createIssue(Issue issue) {
        issue.setId(null);
        return issueRepository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Issue not found with ID: " + id
                ));
    }

    public List<Issue> getIssuesByProject(Long projectId) {
        return issueRepository.findByProjectId(projectId);
    }

    public List<Issue> getIssuesByOwner(Long ownerId) {
        return issueRepository.findByCreatedBy(ownerId);
    }

    public List<Issue> getIssuesByAssignee(Long assigneeId) {
        return issueRepository.findByAssigneeId(assigneeId);
    }

    @Transactional
    public Issue updateIssue(Long id, Issue incomingIssue) {
        Issue existingIssue = getIssueById(id);

        existingIssue.setSummary(incomingIssue.getSummary());
        existingIssue.setDescription(incomingIssue.getDescription());
        existingIssue.setPriority(incomingIssue.getPriority());
        existingIssue.setStatus(incomingIssue.getStatus());
        existingIssue.setProjectId(incomingIssue.getProjectId());
        existingIssue.setAssigneeId(incomingIssue.getAssigneeId());
        existingIssue.setCreatedBy(incomingIssue.getCreatedBy());
        existingIssue.setSprint(incomingIssue.getSprint());
        existingIssue.setStoryPoint(incomingIssue.getStoryPoint());
        existingIssue.setTags(incomingIssue.getTags());
        existingIssue.setType(incomingIssue.getType());

        return issueRepository.save(existingIssue);
    }
}
