package com.hirenest.ai.hirenest_ai_job_portal_service.repository;

import com.hirenest.ai.domain.AiStortListStatus;
import com.hirenest.ai.domain.ApplicationStatus;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.Application;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class ApplicationSpecification {

    public static Specification<Application> forCompanyWithFilters(
            Long companyId,
            Long jobId,
            ApplicationStatus status,
            boolean isStarred,
            AiStortListStatus aiStortListStatus,
            Integer minAiScore
    ){
            return (root, query, cb) -> {
                List<Predicate> predicates = new ArrayList<>();
                predicates.add(cb.equal(root.get("companyId"), companyId));
                if (jobId != null){
                    predicates.add(cb.equal(root.get("jobId"), jobId));
                }
                if (status != null){
                    predicates.add(cb.equal(root.get("status"), status));
                }
                if (isStarred){
                    predicates.add(cb.equal(root.get("isStarred"), isStarred));
                }
                if (aiStortListStatus != null){
                    predicates.add(cb.equal(root.get("aiStortListStatus"), aiStortListStatus));
                }
                if (minAiScore != null){
                    predicates.add(cb.greaterThanOrEqualTo(
                            root.get("aiScore"), minAiScore
                    ));
                }
                return cb.and(predicates.toArray(new Predicate[0]));

            };
    }
}
