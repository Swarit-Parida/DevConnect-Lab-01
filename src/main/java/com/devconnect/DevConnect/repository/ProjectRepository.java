
package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByOwner_DeveloperId(Long developerId);

    @Query("SELECT DISTINCT p FROM Project p JOIN p.owner d JOIN d.skills s WHERE LOWER(s.name) = LOWER(:skill)")
    List<Project> findProjectsBySkill(@Param("skill") String skill);
}
