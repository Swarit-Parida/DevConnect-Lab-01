
package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;

import java.util.List;

public interface ProjectService {

    List<ProjectResponseDTO> getAllProjects();

    ProjectResponseDTO getProjectById(Long projectId);

    ProjectResponseDTO createProject(CreateProjectRequestDTO requestDTO);

    ProjectResponseDTO replaceProject(
            Long projectId, CreateProjectRequestDTO requestDTO);

    ProjectResponseDTO updateProject(
            Long projectId, UpdateProjectRequestDTO updatedValues);

    List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId);

    List<ProjectResponseDTO> getProjectsBySkill(String skill);
}
