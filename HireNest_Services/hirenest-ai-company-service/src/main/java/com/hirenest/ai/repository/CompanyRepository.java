package com.hirenest.ai.repository;

import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;
import com.hirenest.ai.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByOwnerId(Long ownerId);
    Optional<Company> findBySlug(String slug);
    boolean existsByOwnerId(Long ownerId);
    boolean existsByName(String name);
    boolean existsByslug(String slug);
    boolean existsByRegistrationNumber(String registrationNumber);

    @Query("""
        SELECT c FROM Company c
        WHERE (:companyType IS NULL OR c.companyType = :companyType)
          AND (:industryType IS NULL OR c.industryType = :industryType)
          AND (:status IS NULL OR c.status = :status)
        """)
    List<Company> findByFilters(
            @Param("companyType") CompanyType companyType,
            @Param("industryType") IndustryType industryType,
            @Param("status") CompanyStatus status
    );
}
