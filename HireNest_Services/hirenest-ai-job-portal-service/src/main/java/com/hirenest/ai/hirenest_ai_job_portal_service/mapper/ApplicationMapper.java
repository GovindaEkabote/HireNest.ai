package com.hirenest.ai.hirenest_ai_job_portal_service.mapper;

import com.hirenest.ai.domain.ApplicationStatus;
import com.hirenest.ai.dto.request.ApplicationRequest;
import com.hirenest.ai.dto.response.ApplicationResponse;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.JobResponse;
import com.hirenest.ai.dto.response.UserResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.Application;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.ApplicationNote;

import java.util.List;

public class ApplicationMapper {

    public static Application toEntity(
            ApplicationRequest request,
            Long candidateId,
            Long companyId,
            Long employerId
    ){
        if (request == null){
            return null;
        }

        return Application.builder()
                .candidateId(candidateId)
                .jobId(request.getJobId())
                .companyId(companyId)
                .employerId(employerId)
                .resumeId(request.getResumeId())
                .status(ApplicationStatus.PENDING)
                .coverLetter(request.getCoverLetter())
                .availableFrom(request.getAvailableFrom())
                .build();
    }

    public static ApplicationResponse toResponse(
            Application application,
             List<ApplicationNote> notes,
             JobResponse job,
             CompanyResponse company,
            UserResponse candidate
//            ApplicationScreening screening

    ){
        return ApplicationResponse.builder()
                .id(application.getId())
                .candidate(candidate)
                .employerId(application.getEmployerId())
                .jobId(job)
                .companyId(company)
                .status(application.getStatus())
                .resumeId(application.getResumeId())
                .coverLetter(application.getCoverLetter())
                .expectedSalary(application.getExpectedSalary())
                .availableFrom(application.getAvailableFrom())
                .isStarred(application.getIsStarred())
                .notes(notes.stream().map(ApplicationNoteMapper::toResponse).toList())
                .withdrawnAt(application.getWithdrawnAt())
                .withdrawnReason(application.getWithdrawnReason())
                .appliedAt(application.getAppliedAt())
                .updatedAt(application.getUpdatedAt())
//                .screening(toScreeningResponse(screening))
                .build();
    }

}