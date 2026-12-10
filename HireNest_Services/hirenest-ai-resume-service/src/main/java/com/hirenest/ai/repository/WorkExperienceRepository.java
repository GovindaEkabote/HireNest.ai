package com.hirenest.ai.repository;

import com.hirenest.ai.model.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;


import java.util.List;

public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {

    @EntityGraph(attributePaths = {"technologies"})
    List<WorkExperience> findByResumeIdOrderByDisplayOrderAsc(Long resumeId);

}
