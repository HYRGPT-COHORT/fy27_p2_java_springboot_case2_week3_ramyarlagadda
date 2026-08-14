package com.example.its.user.client;

import com.example.its.user.dto.IssueSummary;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * Feign client used to communicate with the Issue Service.
 *
 * <p>Provides operations for retrieving issues associated with users.</p>
 */
@FeignClient(name = "issue-service")
public interface IssueClient {

    /**
     * Retrieves all issues assigned to a specific user.
     */
    @GetMapping("/api/issues/assignee/{assigneeId}")
    List<IssueSummary> getIssuesByAssignee(
            @PathVariable("assigneeId") Long assigneeId
    );
}
