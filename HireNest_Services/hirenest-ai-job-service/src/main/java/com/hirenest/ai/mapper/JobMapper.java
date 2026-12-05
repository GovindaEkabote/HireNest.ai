package com.hirenest.ai.mapper;

import com.hirenest.ai.domain.JobStatus;
import com.hirenest.ai.dto.request.JobRequest;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.JobLocationResponse;
import com.hirenest.ai.dto.response.JobResponse;
import com.hirenest.ai.dto.response.SalaryRangeResponse;
import com.hirenest.ai.model.Job;
import com.hirenest.ai.model.embeddable.JobLocation;
import com.hirenest.ai.model.embeddable.SalaryRange;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {

    public static Job toEntity(Long employId, JobRequest request){
        if(request == null){
            return null;
        }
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
//                .category(request.getCategoryId())
//                .skills(request.getSkillId())
//                .tabs(request.getTagIds())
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

        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .responsibilities(job.getResponsibilities())
                .benefits(job.getBenefits())
                .company(companyResponse)
//                .category(job.getCategoty())
//                .skills(job.getSkillId())
//                .tabs(job.getTagIds())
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

//        if (request.getCategoryId() != null) {
//            job.setCategoryId(request.getCategoryId());
//        }
//
//        if (request.getSkillId() != null) {
//            job.setSkillId(request.getSkillId());
//        }
//
//        if (request.getTagIds() != null) {
//            job.setTagIds(request.getTagIds());
//        }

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
