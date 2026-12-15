package com.hirenest.ai.hirenest_ai_job_portal_service.service.impl;

import com.hirenest.ai.domain.ApplicationStatus;
import com.hirenest.ai.dto.request.ApplicationRequest;
import com.hirenest.ai.dto.request.CompanyApplicationFilterRequest;
import com.hirenest.ai.dto.request.WithdrawApplicationRequest;
import com.hirenest.ai.dto.response.*;
import com.hirenest.ai.exception.AlreadyAppliedException;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.hirenest_ai_job_portal_service.mapper.ApplicationMapper;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.Application;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.ApplicationNote;
import com.hirenest.ai.hirenest_ai_job_portal_service.repository.ApplicationNoteRepository;
import com.hirenest.ai.hirenest_ai_job_portal_service.repository.ApplicationRepository;
import com.hirenest.ai.hirenest_ai_job_portal_service.repository.ApplicationSpecification;
import com.hirenest.ai.hirenest_ai_job_portal_service.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationNoteRepository applicationNoteRepository;

    @Override
    public ApplicationResponse createApplication(Long candidateId, ApplicationRequest request) {

        if (applicationRepository.existsByCandidateIdAndJobId(candidateId, request.getJobId())){
            throw new AlreadyAppliedException("Already Applied for this Job");
        }
        // TODO: fetch Job, fetch Resume from resume service

        Long companyId= 1L;
        Long employerId= 1L;
        Application  application = ApplicationMapper.toEntity(
                request,candidateId, companyId, employerId
        );

        Application savedApplications = applicationRepository.save(application);
        // TODO: AI Screening runs in a background thread, no callback needed
        return buildFullResponse(savedApplications);
    }

    @Override
    public ApplicationResponse getApplicationById(Long id) {
        Application application = getApplicationEntity(id);

        return buildFullResponse(application);
    }

    @Override
    public List<ApplicationResponse> getMyApplications(Long candidateId) {

        return applicationRepository.findByCandidateId(candidateId)
                .stream()
                .map(
                        this::buildFullResponse
                )
                .toList();
    }

    @Override
    public List<ApplicationResponse> getApplicationsForJob(Long jobId) {

        return applicationRepository.findByJobId(jobId)
                .stream()
                .map(
                        this::buildFullResponse
                )
                .toList();
    }

    @Override
    public List<ApplicationResponse> getApplicationsForCompany(Long userId, CompanyApplicationFilterRequest request) {

        // TODO: fetch company by ownerId
        Long companyId = 1L;
        Sort sort=buildSort(request.getSortBy());

        return applicationRepository.findAll(
                        ApplicationSpecification.forCompanyWithFilters(
                                companyId,
                                request.getJobId(),
                                request.getStatus(),
                                request.getIsStarred(),
                                request.getAiStortListStatus(),
                                request.getMinAiScore()
                        ),
                        sort
                )
                .stream()
                .map(this::buildFullResponse)
                .toList();

    }

    @Override
    public ApplicationResponse updateStatus(Long applicationId, Long employerId, ApplicationStatus status) throws Exception {
        Application  application = getApplicationEntity(applicationId);
        assertEmployer(application, employerId);
        if (application.getStatus() == ApplicationStatus.WITHDRAWN){
            throw new Exception("You have already withdrawn");
        }
        application.setStatus(status);
        Application save=applicationRepository.save(application);
        return buildFullResponse(save);
    }

    @Override
    public ApplicationResponse withdraw(Long applicationId, Long candidateId, WithdrawApplicationRequest request) throws Exception {
        Application  application = getApplicationEntity(applicationId);
        assertCandidate(application, candidateId);
        if (application.getStatus() == ApplicationStatus.WITHDRAWN){
            throw new Exception("You have already withdrawn");
        }
        application.setStatus(ApplicationStatus.WITHDRAWN);
        application.setWithdrawnReason(request.getReason());
        Application save=applicationRepository.save(application);
        return buildFullResponse(save);
    }

    @Override
    public ApplicationResponse toggleStar(Long applicationId, Long employerId) throws Exception {
        Application  application = getApplicationEntity(applicationId);
        assertEmployer(application, employerId);
        application.setIsStarred(!application.getIsStarred());
        Application save=applicationRepository.save(application);
        return buildFullResponse(save);
    }

    @Override
    public ApplicationResponse updateApplication() {

        return null;
    }

    @Override
    public void deleteApplication(Long applicationId, Long candidateId) throws Exception {
        Application  application = getApplicationEntity(applicationId);
        assertCandidate(application, candidateId);
        applicationRepository.delete(application);
    }

    @Override
    public Application getApplicationEntity(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(
                        () -> new NotFound("Application Not found..")
                );
    }

    private ApplicationResponse buildFullResponse(
            Application application
    ){
        JobResponse job = JobResponse.builder()
                .id(application.getId())
                .build();
        CompanyResponse company = CompanyResponse.builder()
                .id(application.getCompanyId())
                .build();
        UserResponse candidate = UserResponse.builder()
                .id(application.getCandidateId())
                .build();
        List<ApplicationNote> notes=
                applicationNoteRepository.findByApplicationId(application.getId());

        return ApplicationMapper.toResponse(
                application,
                notes,
                job,
                company,
                candidate
        );
    }

    private Sort buildSort(String sortBy) {
        if ("AI_SCORE_DESC".equals(sortBy)){
            return Sort.by(Sort.Order.desc("aiScore").with(Sort.NullHandling.NULLS_LAST));
        }else if ("AI_SCORE_ASC".equals(sortBy)){
            return Sort.by(Sort.Order.asc("aiScore").with(Sort.NullHandling.NULLS_LAST));
        }
        return Sort.by(Sort.Direction.DESC, "appliedAt");
    }

    private void assertEmployer(Application application, Long employerId) throws Exception {
        if (!application.getEmployerId().equals(employerId)){
            throw new Exception("Your are not the emoloyer for this application");
        }
    }

    private void assertCandidate(Application application, Long candidateId) throws Exception {
        if (!application.getCandidateId().equals(candidateId)){
            throw new Exception("Your are not the owner for this application");
        }
    }
}
