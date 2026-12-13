package com.hirenest.ai.hirenest_ai_job_portal_service.repository;

import com.hirenest.ai.hirenest_ai_job_portal_service.model.ApplicationNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationNoteRepository extends JpaRepository<ApplicationNote, Long> {

    List<ApplicationNote> findByApplicationId(Long applicationId);
}
