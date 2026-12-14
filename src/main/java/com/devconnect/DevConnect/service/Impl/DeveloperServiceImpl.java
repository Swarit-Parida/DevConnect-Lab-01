
package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {
        return developerRepository.findById(developerId)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    @Transactional
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findDevelopersBySkill(skill)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO addDeveloper(
            CreateDeveloperRequestDTO requestDTO) {

        if (developerRepository.findByEmail(requestDTO.getEmail()).isPresent()
                || developerRepository.findByPhoneNumber(
                        requestDTO.getPhoneNumber()).isPresent()) {
            return null;
        }

        Developer developer = new Developer();

        developer.setName(requestDTO.getName());
        developer.setEmail(requestDTO.getEmail());
        developer.setPhoneNumber(requestDTO.getPhoneNumber());
        developer.setBio(requestDTO.getBio());
        developer.setYearsOfExperience(
                requestDTO.getYearsOfExperience().doubleValue());
        developer.setGithubInURL(requestDTO.getGitHubUrl());
        developer.setLinkedInURL(requestDTO.getLinkedInUrl());

        return convertToDTO(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO replaceDeveloper(
            Long developerId, CreateDeveloperRequestDTO requestDTO) {

        Developer developer = developerRepository.findById(developerId)
                .orElse(null);

        if (developer == null) {
            return null;
        }

        boolean emailUsed = developerRepository
                .findByEmail(requestDTO.getEmail())
                .filter(d -> !d.getDeveloperId().equals(developerId))
                .isPresent();

        boolean phoneUsed = developerRepository
                .findByPhoneNumber(requestDTO.getPhoneNumber())
                .filter(d -> !d.getDeveloperId().equals(developerId))
                .isPresent();

        if (emailUsed || phoneUsed) {
            return null;
        }

        developer.setName(requestDTO.getName());
        developer.setEmail(requestDTO.getEmail());
        developer.setPhoneNumber(requestDTO.getPhoneNumber());
        developer.setBio(requestDTO.getBio());
        developer.setYearsOfExperience(
                requestDTO.getYearsOfExperience().doubleValue());
        developer.setGithubInURL(requestDTO.getGitHubUrl());
        developer.setLinkedInURL(requestDTO.getLinkedInUrl());

        return convertToDTO(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO updateDeveloper(
            Long developerId, UpdateDeveloperRequestDTO updatedValues) {

        Developer developer = developerRepository.findById(developerId)
                .orElse(null);

        if (developer == null) {
            return null;
        }

        if (updatedValues.getName() != null) {
            developer.setName(updatedValues.getName());
        }

        if (updatedValues.getEmail() != null) {

            boolean used = developerRepository
                    .findByEmail(updatedValues.getEmail())
                    .filter(d -> !d.getDeveloperId().equals(developerId))
                    .isPresent();

            if (used) {
                return null;
            }

            developer.setEmail(updatedValues.getEmail());
        }

        if (updatedValues.getPhoneNumber() != null) {

            boolean used = developerRepository
                    .findByPhoneNumber(updatedValues.getPhoneNumber())
                    .filter(d -> !d.getDeveloperId().equals(developerId))
                    .isPresent();

            if (used) {
                return null;
            }

            developer.setPhoneNumber(updatedValues.getPhoneNumber());
        }

        if (updatedValues.getBio() != null) {
            developer.setBio(updatedValues.getBio());
        }

        if (updatedValues.getCity() != null) {
            developer.setCity(updatedValues.getCity());
        }

        if (updatedValues.getYearsOfExperience() != null) {
            developer.setYearsOfExperience(
                    updatedValues.getYearsOfExperience());
        }

        if (updatedValues.getLinkedInUrl() != null) {
            developer.setLinkedInURL(updatedValues.getLinkedInUrl());
        }

        if (updatedValues.getGitHubUrl() != null) {
            developer.setGithubInURL(updatedValues.getGitHubUrl());
        }

        return convertToDTO(developerRepository.save(developer));
    }

    private DeveloperResponseDTO convertToDTO(Developer developer) {

        DeveloperResponseDTO response = new DeveloperResponseDTO();

        response.setDeveloperId(developer.getDeveloperId());
        response.setName(developer.getName());
        response.setEmail(developer.getEmail());
        response.setPhoneNumber(developer.getPhoneNumber());
        response.setBio(developer.getBio());
        response.setCity(developer.getCity());
        response.setYearsOfExperience(developer.getYearsOfExperience());
        response.setLinkedInURL(developer.getLinkedInURL());
        response.setGithubInURL(developer.getGithubInURL());
        response.setCreatedAt(developer.getCreatedAt());
        response.setUpdatedAt(developer.getUpdatedAt());

        return response;
    }
}
