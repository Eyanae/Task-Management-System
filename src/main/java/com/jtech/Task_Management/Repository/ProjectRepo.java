package com.jtech.Task_Management.Repository;

import com.jtech.Task_Management.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProjectRepo extends JpaRepository<Project, Long> {
    Optional<Project> findByProjectName(String projectName);

    boolean existsByProjectName(String projectName);
    @Query("SELECT p FROM Project p JOIN p.members m WHERE m.userId = :userId")
    List<Project> findProjectsByUserId(@Param("userId") Long userId);
}
