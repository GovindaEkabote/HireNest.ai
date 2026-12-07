package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.JobSkillRequest;
import com.hirenest.ai.dto.response.JobSkillResponse;
import com.hirenest.ai.model.JobSkill;
import com.hirenest.ai.repository.JobSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@RequiredArgsConstructor
@Component
public class JobSkillMapper {

    private final JobSkillRepository jobSkillRepository;

    public  JobSkill toEntity(JobSkillRequest request){

        if (request == null){
            return null;
        }

        String slug = generateUniqueSlug(request.getName());

        return JobSkill.builder()
                .name(request.getName())
                .slug(slug)
                .active(true)
                .category(request.getCategory())
                .build();
    }

    public  JobSkillResponse toResponse(JobSkill  jobSkill){

        if (jobSkill == null){
            return null;
        }


        return JobSkillResponse.builder()
                .id(jobSkill.getId())
                .name(jobSkill.getName())
                .slug(jobSkill.getSlug())
                .category(jobSkill.getCategory())
                .active(jobSkill.getActive())
                .createdAt(jobSkill.getCreatedAt())
                .updatedAt(jobSkill.getUpdatedAt())
                .build();
    }

    public  JobSkill updateEntity(JobSkill jobSkill, JobSkillRequest request){
        if (request.getName() != null){
            jobSkill.setName(request.getName());
        }
        if (request.getCategory() != null){
            jobSkill.setCategory(request.getCategory());
        }

        return jobSkill;
    }

    private String generateUniqueSlug(String name) {

        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]+", "-");

        if (base.isBlank()) {
            throw new IllegalArgumentException(
                    "Company name cannot generate a valid slug");
        }

        if (!jobSkillRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;

        while (jobSkillRepository.existsBySlug(
                base + "-" + counter)) {
            counter++;
        }

        return base + "-" + counter;
    }
}
