package com.jtech.Task_Management.Service;

import com.jtech.Task_Management.Dto.Requests.TaskRequest;
import com.jtech.Task_Management.Dto.Responses.ProjectResponse;
import com.jtech.Task_Management.Dto.Responses.TaskResponse;
import com.jtech.Task_Management.Dto.Responses.UserResponse;
import com.jtech.Task_Management.Enums.Status;
import com.jtech.Task_Management.Model.Task;
import com.jtech.Task_Management.Repository.TaskRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepo taskRepo;
    private final UserService userService;
    private final ProjectService projectService;

    public TaskService(TaskRepo taskRepo, UserService userService, ProjectService projectService) {
        this.taskRepo = taskRepo;
        this.userService = userService;
        this.projectService = projectService;
    }
    public Long addTask(TaskRequest task) {
        return taskRepo.save(
                Task.builder()
                        .title(task.getTitle())
                        .description(task.getDescription())
                        .status(Status.NotStarted)
                        .startDate(task.getStartDate())
                        .dueDate(task.getDueDate())
                        .user(userService.getUser(task.getUserId()))
                        .project(projectService.getProjectById(task.getProjectId()))
                        .build()
        ).getTaskId();
    }
    public TaskResponse getTaskByTitle(String title){
        return taskResponseMapper(
                taskRepo.findByTitle(title).orElseThrow(
                        () -> new IllegalArgumentException("Task not found")
                )
        );
    }
    public List<TaskResponse> getAllTasks(){
      return tasksMapper(taskRepo.findAll());
    }
    public TaskResponse updateTask(Long taskId,String  status,TaskRequest task){
        Task foundTask= taskRepo.findById(taskId).orElseThrow(
                () -> new RuntimeException("Task not found")
        );

        foundTask.setTitle(task.getTitle());
        foundTask.setDescription(task.getDescription());
        foundTask.setDueDate(task.getDueDate());
        foundTask.setStartDate(task.getStartDate());
        foundTask.setStatus(Status.valueOf(status));
        return taskResponseMapper(taskRepo.save(foundTask));
    }
    public List<TaskResponse> getTasksByUserId(Long userId) {
        return tasksMapper(taskRepo.findByUser_UserId(userId));
    }
    public Long deleteTask(Long taskId) {
        Task task=taskRepo.findById(taskId).orElseThrow(
                () -> new RuntimeException("Task not found")
        );
        taskRepo.delete(task);
        return task.getTaskId();
    }
    public TaskResponse taskResponseMapper(Task task) {
        return TaskResponse.builder()
                .taskId(task.getTaskId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .startDate(task.getStartDate())
                .dueDate(task.getDueDate())
                .assignedUser(
                        UserResponse.builder()
                                .userId(task.getUser().getUserId())
                                .firstName(task.getUser().getFirstName())
                                .surname(task.getUser().getSurname())
                                .email(task.getUser().getEmail())
                                .phone(task.getUser().getPhone())
                                .build()
                )
                .project(
                        ProjectResponse.builder()
                                .projectId(task.getProject().getProjectId())
                                .projectName(task.getProject().getProjectName())
                                .projectDescription(task.getProject().getProjectDescription())
                                .projectStatus(task.getProject().getProjectStatus())
                                .build()
                )
                .build();
    }

    public List<TaskResponse> getTaskByStatus(String status) {
        return tasksMapper(taskRepo.findByStatus(Status.valueOf(status)));
    }
    public List<TaskResponse> getTaskByDate(LocalDate startDate, LocalDate dueDate) {
        return tasksMapper(taskRepo.findTasksWithinRange(startDate,dueDate));
    }
    List<TaskResponse> tasksMapper(List<Task> tasks) {
        return tasks.stream()
                .map(this::taskResponseMapper)
                .collect(Collectors.toList());
    }
}
