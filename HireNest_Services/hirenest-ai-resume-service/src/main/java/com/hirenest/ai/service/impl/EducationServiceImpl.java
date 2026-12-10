package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.EducationRequest;
import com.hirenest.ai.dto.response.EducationResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.EducationMapper;
import com.hirenest.ai.model.Education;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.repository.EducationRepository;
import com.hirenest.ai.service.EducationService;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationServiceImpl implements EducationService {

    private final EducationRepository educationRepository;
    private final EducationMapper educationMapper;
    private final ResumeService resumeService;


    @Override
    public EducationResponse create(Long resumeId, Long candidateId, EducationRequest request) {
        Resume resume= resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        Education education= toEntity(resumeId, request);
        Education saved = educationRepository.save(education);
        return educationMapper.toResponse(saved);
    }

    @Override
    public List<EducationResponse> getEducationDetails(Long resumeId) {
        return educationRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(educationMapper::toResponse)
                .toList();
    }

    @Override
    public EducationResponse updateEducation(Long educationId, Long resumeId, Long candidateId, EducationRequest request) {
        Education education = getEducationEntity(educationId);
        assertOwner(education.getResume(),candidateId);
        Education update=educationRepository.save(educationMapper.toUpdate(education, request));
        return educationMapper.toResponse(update);
    }

    @Override
    public void deleteEducation(Long educationId, Long resumeId, Long candidateId) {
        Education education = getEducationEntity(educationId);
        assertOwner(education.getResume(),candidateId);
        educationRepository.delete(education);
    }

    @Override
    public Education getEducationEntity(Long educationId) {

        return educationRepository.findById(educationId)
                .orElseThrow(
                        () -> new NotFound("Education Details Deleted Successfully..")
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found");
        }
    }

    private Education toEntity(Long resumeId, EducationRequest request){
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }

        return Education.builder()
                .resume(resume)
                .institutionName(request.getInstitutionName())
                .degree(request.getDegree())
                .fieldOfStudy(request.getFieldOfStudy())
                .grade(request.getGrade())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentlyStudying(Boolean.TRUE.equals(request.getIsCurrentlyStudying()))
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }
}
