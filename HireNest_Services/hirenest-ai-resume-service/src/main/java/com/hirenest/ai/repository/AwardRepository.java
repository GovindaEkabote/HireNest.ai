package com.hirenest.ai.repository;

import com.hirenest.ai.model.Award;
import com.hirenest.ai.model.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AwardRepository extends JpaRepository<Award, Long> {
    List<Award> findByResume_IdOrderByDisplayOrderAsc(Long resumeId);
}
