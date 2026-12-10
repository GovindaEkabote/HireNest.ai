package com.hirenest.ai.repository;

import com.hirenest.ai.model.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LanguageRepository extends JpaRepository<Language, Long> {

    List<Language> findByResume_IdOrderByDisplayOrderAsc(Long resumeId);
}
