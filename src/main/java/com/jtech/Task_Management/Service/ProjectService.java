package com.jtech.Task_Management.Service;

import com.jtech.Task_Management.Dto.Requests.ProjectRequest;
import com.jtech.Task_Management.Dto.Responses.ProjectRes;
import com.jtech.Task_Management.Dto.Responses.ProjectResponse;
import com.jtech.Task_Management.Dto.Responses.TaskResponse;
import com.jtech.Task_Management.Dto.Responses.UserResponse;
import com.jtech.Task_Management.Enums.Status;
import com.jtech.Task_Management.Model.Project;
import com.jtech.Task_Management.Model.ProjectFile;
import com.jtech.Task_Management.Model.User;
import com.jtech.Task_Management.Repository.ProjectFileRepository;
import com.jtech.Task_Management.Repository.ProjectRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepo projectRepository;
    private final ProjectFileRepository projectFileRepository;
    private final UserService userService;

    private final String uploadDir = "uploads/projects/";

  /*  public Long addProject(ProjectRequest projectRequest,MultipartFile file) {
        projectValidator(projectRequest);

    return storeFile(projectRepository.save(
            Project.builder()
                    .projectName(projectRequest.getProjectName())
                    .projectDescription(projectRequest.getProjectDescription())
                    .projectStatus(Status.valueOf(projectRequest.getProjectStatus()))
                    .build()
    ), file);

    }*/
  public Long addProject(ProjectRequest projectRequest, MultipartFile[] files) {
      projectValidator(projectRequest);

      Project savedProject = projectRepository.save(
              Project.builder()
                      .projectName(projectRequest.getProjectName())
                      .projectDescription(projectRequest.getProjectDescription())
                      .projectStatus(Status.valueOf(projectRequest.getProjectStatus()))
                      .build()
      );

      if (files != null && files.length > 0) {
          for (MultipartFile file : files) {
              storeFile(savedProject, file);
          }
      }

      return savedProject.getProjectId();
  }

    public ProjectResponse getProject(Long projectId) {
        return projectResponseMapping(projectRepository.findById(projectId).orElseThrow(
                () -> new IllegalArgumentException("Project not found")
        ));
    }
    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId).orElseThrow(
                () -> new IllegalArgumentException("Project not found")
        );
    }
    public List<ProjectResponse> getAllProjects() {
    return projectRepository.findAll().stream()
                .map(this::projectResponseMapping)
                .toList();
    }
    public Long assignUsersProject(Long projectId, List<Long> userIds) {
      Project existingProject=getProjectById(projectId);
        Set<User> userList = userIds.stream()
                .map(userService::getUser)
                .collect(Collectors.toSet());
        existingProject.setMembers(userList);
     return projectRepository.save(existingProject).getProjectId();
    }
    public ProjectResponse projectResponseMapping(Project project) {
     return ProjectResponse.builder()
                .projectId(project.getProjectId())
                .projectName(project.getProjectName())
                .projectDescription(project.getProjectDescription())
                .projectStatus(project.getProjectStatus())
                .members(
                        project.getMembers().stream()
                                .map(member ->
                                     UserResponse.builder()
                                            .userId(member.getUserId())
                                            .firstName(member.getFirstName())
                                            .surname(member.getSurname())
                                            .email(member.getEmail())
                                            .phone(member.getPhone())
                                            .build()

                                )
                                .collect(Collectors.toSet())
                )
             .tasks(
                     project.getTasks().stream()
                             .map(task ->
                                     TaskResponse.builder()
                                             .taskId(task.getTaskId())
                                             .title(task.getTitle())
                                             .status(task.getStatus())
                                             .description(task.getDescription())
                                             .startDate(task.getStartDate())
                                             .dueDate(task.getDueDate())
                                             .build()

                             )
                             .collect(Collectors.toList())
             )
                .build();

    }
    public List<ProjectRes> getUserProjects(Long userId) {
        return projectRepository.findProjectsByUserId(userId).stream()
                .map(project ->
                    ProjectRes.builder()
                            .projectId(project.getProjectId())
                            .projectName(project.getProjectName())
                            .projectDescription(project.getProjectDescription())
                            .projectStatus(project.getProjectStatus())
                            .build()
                )
                .collect(Collectors.toList());
    }
    public void projectValidator(ProjectRequest projectRequest){
        if (projectRepository.existsByProjectName(projectRequest.getProjectName())) {
            throw new IllegalArgumentException("Project with the name " + projectRequest.getProjectName() + " already exists");
        }

    }
    public Long uploadFiles(Long projectId, MultipartFile[] files){
      Project savedProject=getProjectById(projectId);
        if (files != null && files.length > 0) {
            for (MultipartFile file : files) {
                storeFile(savedProject, file);
            }
        }
        return savedProject.getProjectId();
    }

    public Long storeFile(Project project, MultipartFile file) {

        try {
            // create project-specific directory if not exists
            Path projectPath = Paths.get(uploadDir + project.getProjectId());
            Files.createDirectories(projectPath);

            // save file to filesystem
            Path filePath = projectPath.resolve(file.getOriginalFilename());
            Files.write(filePath, file.getBytes());

            // save metadata to DB
            ProjectFile projectFile = ProjectFile.builder()
                    .fileName(file.getOriginalFilename())
                    .fileType(file.getContentType())
                    .filePath(filePath.toString())
                    .project(project)
                    .build();

          projectFileRepository.save(projectFile);
          return project.getProjectId();

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }
    public ProjectFile getFileById(Long fileId) {
        return projectFileRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found with id " + fileId));
    }

    public byte[] downloadFile(Long fileId) throws IOException {
        ProjectFile projectFile = getFileById(fileId);
        Path path = Paths.get(projectFile.getFilePath());
        return Files.readAllBytes(path);
    }

   public List<ProjectFile> getProjectFiles(Long projectId) {
        return projectFileRepository.findByProject_ProjectId(projectId);
    }

    /*public byte[] downloadFile(Long fileId) throws IOException {
        ProjectFile projectFile = projectFileRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found"));
        return Files.readAllBytes(Paths.get(projectFile.getFilePath()));
    }*/
}
