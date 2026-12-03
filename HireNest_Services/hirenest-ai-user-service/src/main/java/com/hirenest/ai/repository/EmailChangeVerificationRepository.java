package com.hirenest.ai.repository;


import com.hirenest.ai.model.EmailChangeVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface EmailChangeVerificationRepository extends JpaRepository<EmailChangeVerification, Long> {

    Optional<EmailChangeVerification> findByUserId(Long userId);
    void deleteByUserId(Long userId);

}
