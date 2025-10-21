package com.jtech.Task_Management.Dto.Responses;

import com.jtech.Task_Management.Enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TaskResponse {
    private Long taskId;
    private String title;
    private String description;
    private Status status;
    private LocalDate startDate;
    private LocalDate dueDate;
    private UserResponse assignedUser;
    private ProjectResponse project;
}
