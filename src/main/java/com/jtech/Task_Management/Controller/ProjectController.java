package com.jtech.Task_Management.Controller;

import com.jtech.Task_Management.Dto.Requests.ProjectRequest;
import com.jtech.Task_Management.Dto.Responses.ProjectRes;
import com.jtech.Task_Management.Dto.Responses.ProjectResponse;
import com.jtech.Task_Management.Model.ProjectFile;
import com.jtech.Task_Management.Service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping(consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<Long> createProject(
            @RequestPart("project") ProjectRequest projectRequest,
            @RequestPart(value = "files", required = false) MultipartFile[] files) {

        Long projectId = projectService.addProject(projectRequest, files);
        return ResponseEntity.ok(projectId);
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> getProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getProject(projectId));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }


    @PostMapping("/{projectId}/assign-users")
    public ResponseEntity<Long> assignUsersToProject(
            @PathVariable Long projectId,
            @RequestBody List<Long> userIds) {

        Long updatedProjectId = projectService.assignUsersProject(projectId, userIds);
        return ResponseEntity.ok(updatedProjectId);
    }


    @PostMapping(value = "/{projectId}/files", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Long> uploadFiles(
            @PathVariable Long projectId,
            @RequestPart("files") MultipartFile[] files) {

        Long updatedProjectId = projectService.uploadFiles(projectId, files);
        return ResponseEntity.ok(updatedProjectId);
    }


    @GetMapping("/{projectId}/files")
    public ResponseEntity<List<ProjectFile>> getProjectFiles(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getProjectFiles(projectId));
    }

    @GetMapping("/files/{fileId}/download")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long fileId) throws IOException {
        ProjectFile file = projectService.getFileById(fileId);
        byte[] fileData = projectService.downloadFile(fileId);

        ByteArrayResource resource = new ByteArrayResource(fileData);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getFileName() + "\"")
                .body(resource);
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProjectRes>> getUserProjects(@PathVariable Long userId) {
        return ResponseEntity.ok(projectService.getUserProjects(userId));
    }
}
