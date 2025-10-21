package com.jtech.Task_Management.Repository;

import com.jtech.Task_Management.Model.ProjectFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectFileRepository extends JpaRepository<ProjectFile, Long> {
    List<ProjectFile> findByProject_ProjectId(Long projectId);
}
