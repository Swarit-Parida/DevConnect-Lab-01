
package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(
            ProjectRepository projectRepository,
            DeveloperRepository developerRepository) {

        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional
    public ProjectResponseDTO getProjectById(Long projectId) {
        return projectRepository.findById(projectId)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    @Transactional
    public ProjectResponseDTO createProject(
            CreateProjectRequestDTO requestDTO) {

        Developer owner = developerRepository.findById(
                requestDTO.getOwnerId()).orElse(null);

        if (owner == null) {
            return null;
        }

        Project project = new Project();

        project.setTitle(requestDTO.getTitle());
        project.setDescription(requestDTO.getDescription());
        project.setStatus(requestDTO.getStatus());
        project.setOwner(owner);

        return convertToDTO(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectResponseDTO replaceProject(
            Long projectId, CreateProjectRequestDTO requestDTO) {

        Project project = projectRepository.findById(projectId)
                .orElse(null);

        if (project == null) {
            return null;
        }

        Developer owner = developerRepository.findById(
                requestDTO.getOwnerId()).orElse(null);

        if (owner == null) {
            return null;
        }

        project.setTitle(requestDTO.getTitle());
        project.setDescription(requestDTO.getDescription());
        project.setStatus(requestDTO.getStatus());
        project.setOwner(owner);

        return convertToDTO(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectResponseDTO updateProject(
            Long projectId, UpdateProjectRequestDTO updatedValues) {

        Project project = projectRepository.findById(projectId)
                .orElse(null);

        if (project == null) {
            return null;
        }

        if (updatedValues.getTitle() != null) {
            project.setTitle(updatedValues.getTitle());
        }

        if (updatedValues.getDescription() != null) {
            project.setDescription(updatedValues.getDescription());
        }

        if (updatedValues.getStatus() != null) {
            project.setStatus(updatedValues.getStatus());
        }

        if (updatedValues.getOwnerId() != null) {

            Developer owner = developerRepository.findById(
                    updatedValues.getOwnerId()).orElse(null);

            if (owner == null) {
                return null;
            }

            project.setOwner(owner);
        }

        return convertToDTO(projectRepository.save(project));
    }

    @Override
    @Transactional
    public List<ProjectResponseDTO> getProjectsByDeveloperId(
            Long developerId) {

        return projectRepository.findByOwner_DeveloperId(developerId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {

        return projectRepository.findProjectsBySkill(skill)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private ProjectResponseDTO convertToDTO(Project project) {

        ProjectResponseDTO response = new ProjectResponseDTO();

        response.setProjectId(project.getProjectId());
        response.setTitle(project.getTitle());
        response.setDescription(project.getDescription());
        response.setStatus(project.getStatus());
        response.setOwnerId(project.getOwner().getDeveloperId());
        response.setOwnerName(project.getOwner().getName());
        response.setCreatedAt(project.getCreatedAt());
        response.setUpdatedAt(project.getUpdatedAt());

        return response;
    }
}
