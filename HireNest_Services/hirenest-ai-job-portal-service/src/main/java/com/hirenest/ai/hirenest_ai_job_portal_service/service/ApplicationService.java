package com.hirenest.ai.hirenest_ai_job_portal_service.service;

import com.hirenest.ai.domain.ApplicationStatus;
import com.hirenest.ai.dto.request.ApplicationRequest;
import com.hirenest.ai.dto.request.CompanyApplicationFilterRequest;
import com.hirenest.ai.dto.request.WithdrawApplicationRequest;
import com.hirenest.ai.dto.response.ApplicationResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.Application;

import java.util.List;

public interface ApplicationService {

    ApplicationResponse createApplication(
            Long candidateId,
            ApplicationRequest request
    );

    ApplicationResponse getApplicationById(Long id);

    List<ApplicationResponse> getMyApplications(Long candidateId);

    ApplicationResponse updateApplication();

    List<ApplicationResponse> getApplicationsForJob(Long jobId);

    List<ApplicationResponse> getApplicationsForCompany(Long userId, CompanyApplicationFilterRequest request);

    ApplicationResponse updateStatus(
            Long applicationId,
            Long employerId,
            ApplicationStatus status) throws Exception;

    ApplicationResponse withdraw(
            Long applicationId,
            Long candidateId,
            WithdrawApplicationRequest request
    ) throws Exception;

    ApplicationResponse toggleStar(Long applicationId, Long employerId) throws Exception;

    void deleteApplication(Long applicationId, Long candidateId) throws Exception;


    Application getApplicationEntity(Long id);
}
