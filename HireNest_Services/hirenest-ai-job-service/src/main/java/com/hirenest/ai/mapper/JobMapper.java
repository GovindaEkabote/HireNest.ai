package com.hirenest.ai.mapper;

import com.hirenest.ai.domain.JobStatus;
import com.hirenest.ai.dto.request.JobRequest;
import com.hirenest.ai.dto.response.*;
import com.hirenest.ai.model.Job;
import com.hirenest.ai.model.JobCategory;
import com.hirenest.ai.model.JobSkill;
import com.hirenest.ai.model.JobTag;
import com.hirenest.ai.model.embeddable.JobLocation;
import com.hirenest.ai.model.embeddable.SalaryRange;
import com.hirenest.ai.service.JobCategoryService;
import com.hirenest.ai.service.JobSkillService;
import com.hirenest.ai.service.JobTagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JobMapper {

   private static JobCategoryService jobCategoryService;
   private static JobSkillService jobSkillService;
   private static JobTagService jobTagService;

    public static Job toEntity(Long employId, JobRequest request){
        if(request == null){
            return null;
        }

        JobCategory category = jobCategoryService.getCategoryEntityById(request.getCategoryId());

        Set<JobSkill> jobSkills= request.getSkillId() != null ?
                jobSkillService.getSkillsByIds(request.getSkillId()) :
                Collections.emptySet();

        Set<JobTag> jobTags = request.getTagIds() != null ?
                jobTagService.getTagsByIds(request.getTagIds()) :
                Collections.emptySet();

        return Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .requirements(request.getRequirements())
                .benefits(request.getBenefits())
                .companyId(1L)
                .employerId(employId)
                .jobLocation(
                        request.getJobLocation() == null ? null :
                                JobLocation.builder()
                                        .address(request.getJobLocation().getAddress())
                                        .city(request.getJobLocation().getCity())
                                        .country(request.getJobLocation().getCountry())
                                        .state(request.getJobLocation().getState())
                                        .zipCode(request.getJobLocation().getZipCode())
                                        .build()
                )
                .category(category)
                .skills(jobSkills)
                .tabs(jobTags)
                .salaryRange(
                        request.getSalaryRange() == null ? null :
                                SalaryRange.builder()
                                        .minSalary(request.getSalaryRange().getMinSalary())
                                        .maxSalary(request.getSalaryRange().getMaxSalary())
                                        .build()
                )
                .jobType(request.getJobType())
                .workMode(request.getWorkMode())
                .experienceLevel(request.getExperienceLevel())
                .status(JobStatus.OPEN)
                .openings(request.getOpenings())
                .applicationDeadLine(request.getApplicationDeadLine())
                .expires(request.getExpires())
                .build();
    }

    public static JobResponse toResponse(Job job, CompanyResponse companyResponse){
        if (job == null){
            return null;
        }

        Set<JobSkillResponse> jobSkills=  job.getSkills() == null
                ?Collections.emptySet() : job.getSkills().stream().map(
                        JobSkillMapper::toResponse
        ).collect(Collectors.toSet());

        Set<JobTagResponse> jobTags = job.getTabs() == null
                ? Collections.emptySet()
                : job.getTabs().stream().map(
                        JobTagMapper::toResponse
        ).collect(Collectors.toSet());

        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .responsibilities(job.getResponsibilities())
                .benefits(job.getBenefits())
                .company(companyResponse)
                .category(JobCategoryMapper.toCategoryResponse(job.getCategory(),false))
                .skills(jobSkills)
                .tabs(jobTags)
                .jobLocation(
                        job.getJobLocation() == null ? null :
                                JobLocationResponse.builder()
                                        .address(job.getJobLocation().getAddress())
                                        .city(job.getJobLocation().getCity())
                                        .country(job.getJobLocation().getCountry())
                                        .state(job.getJobLocation().getState())
                                        .zipCode(job.getJobLocation().getZipCode())
                                        .build()
                )
                .salaryRange(
                        job.getSalaryRange() == null ? null :
                                SalaryRangeResponse.builder()
                                        .minSalary(job.getSalaryRange().getMinSalary())
                                        .maxSalary(job.getSalaryRange().getMaxSalary())
                                        .build()
                )
                .jobType(job.getJobType())
                .workMode(job.getWorkMode())
                .experienceLevel(job.getExperienceLevel())
                .status(job.getStatus())
                .openings(job.getOpenings())
                .applicationDeadLine(job.getApplicationDeadLine())
                .expires(job.getExpires())
                .active(job.getActive())
                .createdAt(job.getCreatedAt())
                .updatedAt(job.getUpdatedAt())
                .publishedAt(job.getPublishedAt())
                .closedAt(job.getClosedAt())
                .build();
    }


    public static Job updateEntity(Job job, JobRequest request) {

        JobCategory category = jobCategoryService.getCategoryEntityById(request.getCategoryId());

        Set<JobSkill> jobSkills= request.getSkillId() != null ?
                jobSkillService.getSkillsByIds(request.getSkillId()) :
                Collections.emptySet();

        Set<JobTag> jobTags = request.getTagIds() != null ?
                jobTagService.getTagsByIds(request.getTagIds()) :
                Collections.emptySet();



        if (job == null || request == null) {
            return job;
        }

        if (request.getTitle() != null) {
            job.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            job.setDescription(request.getDescription());
        }

        if (request.getRequirements() != null) {
            job.setRequirements(request.getRequirements());
        }

        if (request.getResponsibilities() != null) {
            job.setResponsibilities(request.getResponsibilities());
        }

        if (request.getBenefits() != null) {
            job.setBenefits(request.getBenefits());
        }

        if (request.getCategoryId() != null) {
            job.setCategory(category);
        }

        if (request.getSkillId() != null) {
            job.setSkills(jobSkills);
        }

        if (request.getTagIds() != null) {
            job.setTabs(jobTags);
        }

        if (request.getJobLocation() != null) {
            job.setJobLocation(
                    JobLocation.builder()
                            .address(request.getJobLocation().getAddress())
                            .city(request.getJobLocation().getCity())
                            .country(request.getJobLocation().getCountry())
                            .state(request.getJobLocation().getState())
                            .zipCode(request.getJobLocation().getZipCode())
                            .build()
            );
        }

        if (request.getSalaryRange() != null) {
            job.setSalaryRange(
                    SalaryRange.builder()
                            .minSalary(request.getSalaryRange().getMinSalary())
                            .maxSalary(request.getSalaryRange().getMaxSalary())
                            .build()
            );
        }

        if (request.getJobType() != null) {
            job.setJobType(request.getJobType());
        }

        if (request.getWorkMode() != null) {
            job.setWorkMode(request.getWorkMode());
        }

        if (request.getExperienceLevel() != null) {
            job.setExperienceLevel(request.getExperienceLevel());
        }

        if (request.getOpenings() != null) {
            job.setOpenings(request.getOpenings());
        }

        if (request.getApplicationDeadLine() != null) {
            job.setApplicationDeadLine(request.getApplicationDeadLine());
        }

        if (request.getExpires() != null) {
            job.setExpires(request.getExpires());
        }

        return job;
    }

}
