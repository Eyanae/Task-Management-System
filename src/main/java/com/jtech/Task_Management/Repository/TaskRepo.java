package com.jtech.Task_Management.Repository;

import com.jtech.Task_Management.Enums.Status;
import com.jtech.Task_Management.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TaskRepo extends JpaRepository<Task,Long> {
   Optional<Task> findByTitle(String title);

   List<Task> findByStatus(Status status);
   @Query("SELECT t FROM Task t WHERE t.startDate <= :endDate AND t.dueDate >= :startDate")
   List<Task> findTasksWithinRange(@Param("startDate") LocalDate startDate,
                                   @Param("endDate") LocalDate endDate);
   List<Task> findByUser_UserId(Long userId);
}
