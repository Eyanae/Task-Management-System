package com.jtech.Task_Management.Dto.Responses;

import com.jtech.Task_Management.Enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProjectRes {
    private Long projectId;
    private String projectName;
    private String projectDescription;
    private Status projectStatus;
}
