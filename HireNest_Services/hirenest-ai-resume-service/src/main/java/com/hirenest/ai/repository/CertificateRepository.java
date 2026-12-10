package com.hirenest.ai.repository;

import com.hirenest.ai.model.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    List<Certificate> findByResume_IdOrderByDisplayOrderAsc(Long resumeId);

}
