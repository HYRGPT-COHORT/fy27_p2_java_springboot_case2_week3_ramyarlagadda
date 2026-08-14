package com.example.its.project.Repository;

import com.example.its.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for performing database operations on Project entities.
 */
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByProjectOwner(Long projectOwner);

    Optional<Project> findByProjectNameIgnoreCase(String projectName);
}
