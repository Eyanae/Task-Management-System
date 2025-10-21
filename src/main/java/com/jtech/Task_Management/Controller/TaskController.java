package com.jtech.Task_Management.Controller;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jtech.Task_Management.Dto.Requests.TaskRequest;
import com.jtech.Task_Management.Service.TaskService;
import com.jtech.Task_Management.Utils.ApiResponse;
import com.jtech.Task_Management.Utils.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1")
public class TaskController {
    private final TaskService taskService;
    private final GenericResponse genericResponse;

    public TaskController(TaskService taskService, GenericResponse genericResponse) {
        this.taskService = taskService;
        this.genericResponse = genericResponse;
    }
    @PostMapping("/tasks")
    ResponseEntity<ApiResponse> addTask(@RequestBody TaskRequest taskRequest) {
       return genericResponse.response(taskService.addTask(taskRequest), HttpStatus.CREATED);
    }
    @GetMapping("/tasks")
    ResponseEntity<ApiResponse> getAllTasks() {
        return genericResponse.response(taskService.getAllTasks(), HttpStatus.OK);
    }
    @GetMapping("/tasks/by-title")
    ResponseEntity<ApiResponse> getTaskByTitle(@RequestParam String title) {
        return genericResponse.response(taskService.getTaskByTitle(title), HttpStatus.OK);
    }
    @GetMapping("/user/{userId}")
    ResponseEntity<ApiResponse> getTaskByUserId(@PathVariable Long userId) {
        return genericResponse.response(taskService.getTasksByUserId(userId),HttpStatus.OK);
    }
    @GetMapping("/tasks/by-status")
    ResponseEntity<ApiResponse> getTaskByStatus(@RequestParam String status) {
        return genericResponse.response(taskService.getTaskByStatus(status), HttpStatus.OK);
    }
    @GetMapping("/tasks/by-date")
    ResponseEntity<ApiResponse> getTaskByStatus(@RequestParam @JsonFormat(pattern = "yyyy-MM-dd")LocalDate startDate, @RequestParam @JsonFormat(pattern = "yyyy-MM-dd")LocalDate endDate) {
        return genericResponse.response(taskService.getTaskByDate(startDate,endDate), HttpStatus.OK);
    }
    @PutMapping("/tasks/{taskId}")
    ResponseEntity<ApiResponse> updateTask(@PathVariable Long taskId,@RequestParam String status, @RequestBody TaskRequest taskRequest) {
        return genericResponse.response(taskService.updateTask(taskId, status, taskRequest), HttpStatus.OK);
    }
    @DeleteMapping("/tasks/{taskId}")
    ResponseEntity<ApiResponse> deleteTask(@PathVariable Long taskId) {
        return genericResponse.response(taskService.deleteTask(taskId), HttpStatus.OK);
    }
}
