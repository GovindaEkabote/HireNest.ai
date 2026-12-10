package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.LanguageRequest;
import com.hirenest.ai.dto.response.LanguageResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.LanguageMapper;
import com.hirenest.ai.model.Language;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.repository.LanguageRepository;
import com.hirenest.ai.service.LanguageService;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LanguageServiceImpl implements LanguageService {

    private final LanguageRepository languageRepository;
    private final LanguageMapper languageMapper;
    private final ResumeService resumeService;

    @Override
    public LanguageResponse addLanguage(Long resumeId, Long candidateId, LanguageRequest request) {
        Resume resume= resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        Language language = toEntity(resumeId,request);
        Language save = languageRepository.save(language);
        return languageMapper.toResponse(save);
    }

    @Override
    public List<LanguageResponse> getLanguageDetails(Long languageId) {
        return languageRepository.findByResume_IdOrderByDisplayOrderAsc(languageId)
                .stream()
                .map(languageMapper::toResponse)
                .toList();
    }

    @Override
    public LanguageResponse updateLanguage(
            Long languageId,
            Long resumeId,
            Long candidateId,
            LanguageRequest request
    ) {
        Language language = getLanguageEntity(languageId);

        assertOwner(language.getResume(), candidateId);

        if (!language.getResume().getId().equals(resumeId)) {
            throw new NotFound("Language Details not found");
        }

        Language update = languageRepository.save(
                languageMapper.toUpdate(language, request)
        );

        return languageMapper.toResponse(update);
    }

    @Override
    public void deleteLanguage(
            Long languageId,
            Long resumeId,
            Long candidateId
    ) {
        Language language = getLanguageEntity(languageId);

        assertOwner(language.getResume(), candidateId);

        if (!language.getResume().getId().equals(resumeId)) {
            throw new NotFound("Language Details not found");
        }

        languageRepository.delete(language);
    }

    @Override
    public Language getLanguageEntity(Long languageId) {
        return languageRepository.findById(languageId)
                .orElseThrow(
                        () -> new NotFound("Language Details not found")
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found");
        }
    }

    private Language toEntity(Long resumeId, LanguageRequest request){
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }

        return Language.builder()
                .resume(resume)
                .languageName(request.getLanguageName())
                .proficiency(request.getProficiency())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }
}
