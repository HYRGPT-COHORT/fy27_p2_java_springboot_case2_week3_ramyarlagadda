package com.example.its.project.client;

import com.example.its.project.dto.IssueSummary;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Feign client for communicating with the Issue Service.
 */
@FeignClient(name = "issue-service")
public interface IssueClient {

    /**
     * Retrieves issues associated with a project.
     */
    @GetMapping("/api/issues/project/{projectId}")
    List<IssueSummary> getIssuesByProjectId(
            @PathVariable("projectId") Long projectId
    );
}
