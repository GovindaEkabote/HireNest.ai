package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.CreateResumeRequest;
import com.hirenest.ai.dto.response.*;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.*;
import com.hirenest.ai.model.PersonalInfo;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.repository.*;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final WorkExperienceRepository workExperienceRepository;
    private final EducationRepository educationRepository;
    private final ProjectRepository projectRepository;
    private final LanguageRepository languageRepository;
    private final AwardRepository awardRepository;
    private final CertificateRepository certificateRepository;
    private final ResumeSkillRepository resumeSkillRepository;

    private final  WorkExperienceMapper workExperienceMapper;
    private final EducationMapper educationMapper;
    private final ProjectMapper projectMapper;
    private final LanguageMapper languageMapper;
    private final AwardMapper awardMapper;
    private final CertificateMapper certificateMapper;


    @Override
    public ResumeResponse createResume(Long candidateId, CreateResumeRequest request) {
      if (Boolean.TRUE.equals(request.getIsDefault())){
        resumeRepository.findByCandidateIdAndIsDefaultTrue(candidateId)
                .ifPresent(existing -> {
                    existing.setIsDefault(false);
                    resumeRepository.save(existing);
                });
      }
      Resume saved = resumeRepository.save(ResumeMapper.toEntity(candidateId,request));
      return buildFullResponse(saved);
    }

    @Override
    public ResumeResponse getMyResumeById(Long resumeId, Long candidateId) {
        Resume resume= getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        return buildFullResponse(resume);
    }

    @Override
    public List<ResumeResponse> getMyResumes(Long candidateId) {
        return resumeRepository.findByCandidateIdAndActiveTrue(candidateId)
                .stream()
                .map(this::buildFullResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ResumeResponse updatePersonalInfo(Long resumeId, Long candidateId, PersonalInfoResponse response) {
        Resume resume =getResumeEntity(resumeId);
        assertOwner(resume,candidateId);

        PersonalInfo personalInfo = resume.getPersonalInfo();

        if (personalInfo == null) {
            personalInfo = new PersonalInfo();
        }

        if (response.getFirstName()!=null){
            personalInfo.setFirstName(response.getFirstName());
        }
        if (response.getLastName()!=null){
            personalInfo.setLastName(response.getLastName());
        }
        if (response.getHeadline()!=null){
            personalInfo.setHeadline(response.getHeadline());
        }
        if (response.getEmail()!=null){
            personalInfo.setEmail(response.getEmail());
        }
        if (response.getPhone()!=null){
            personalInfo.setPhone(response.getPhone());
        }
        if (response.getCity()!=null){
            personalInfo.setCity(response.getCity());
        }
        if (response.getCountry()!=null){
            personalInfo.setCountry(response.getCountry());
        }
        if (response.getLinkedinUrl()!=null){
            personalInfo.setLinkedinUrl(response.getLinkedinUrl());
        }
        if (response.getGitHubUrl()!=null){
            personalInfo.setGitHubUrl(response.getGitHubUrl());
        }
        if (response.getPortfolioUrl()!=null){
            personalInfo.setPortfolioUrl(response.getPortfolioUrl());
        }
        if (response.getWebsiteUrl()!=null){
            personalInfo.setWebsiteUrl(response.getWebsiteUrl());
        }
        resume.setPersonalInfo(personalInfo);
        Resume updated = resumeRepository.save(resume);
        return buildFullResponse(updated);
    }

    @Override
    public ResumeResponse updateSummary(Long resumeId, Long candidateId, String summary) {

        Resume resume =getResumeEntity(resumeId);
        assertOwner(resume,candidateId);
        resume.setSummary(summary);
        Resume updated= resumeRepository.save(resume);
        return buildFullResponse(updated);
    }

    @Override
    public ResumeResponse setDefaultResume(Long resumeId, Long candidateId) {
        Resume resume =getResumeEntity(resumeId);
        assertOwner(resume,candidateId);
        resumeRepository.findByCandidateIdAndIsDefaultTrue(candidateId)
                .ifPresent(existing -> {
                    existing.setIsDefault(false);
                    resumeRepository.save(existing);
                });
        resume.setIsDefault(true);
        Resume updated= resumeRepository.save(resume);
        return buildFullResponse(updated);
    }

    @Override
    public void deleteResume(Long resumeId, Long candidateId) {
        Resume resume =getResumeEntity(resumeId);
        assertOwner(resume,candidateId);
        resume.setActive(false);
        resume.setIsDefault(false);
        resumeRepository.save(resume);
    }

    @Override
    public Resume getResumeEntity(Long resumeId) {

        return resumeRepository.findById(resumeId)
                .orElseThrow(
                        () -> new NotFound("Resume Not Found with this "+ resumeId)
                );
    }

    private ResumeResponse buildFullResponse(Resume resume){

        Long resumeId = resume.getId();

        List<WorkExperienceResponse> workExperienceResponses = workExperienceRepository.findByResumeIdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(workExperienceMapper::toResponse)
                .toList();

        List<EducationResponse> educationResponses = educationRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(educationMapper::toResponse)
                .toList();

        List<ResumeSkillResponse> skillResponses = resumeSkillRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(ResumeSkillMapper::toResponse)
                .toList();

        List<ProjectResponse> projectResponses = projectRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(projectMapper::toResponse)
                .toList();

        List<LanguageResponse> languageResponses = languageRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(languageMapper::toResponse)
                .toList();

        List<AwardResponse> awardResponses = awardRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(awardMapper::toResponse)
                .toList();

        List<CertificateResponse>certificateResponses = certificateRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(certificateMapper::toResponse)
                .toList();
        return ResumeMapper.toResponse(resume,
                workExperienceResponses,
                educationResponses,
                skillResponses,
                projectResponses,
                languageResponses,
                awardResponses,
                certificateResponses
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found with this"+resume);
        }
    }
}
