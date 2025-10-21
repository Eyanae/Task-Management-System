package com.jtech.Task_Management.Dto.Responses;

import com.jtech.Task_Management.Enums.Status;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProjectResponse {
    private Long projectId;
    private String projectName;
    private String projectDescription;
    private Status projectStatus;
    private Set<UserResponse> members;
    private List<TaskResponse> tasks;
}
