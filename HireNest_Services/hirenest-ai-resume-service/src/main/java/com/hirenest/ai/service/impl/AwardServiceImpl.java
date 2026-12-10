package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.AwardRequest;
import com.hirenest.ai.dto.response.AwardResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.AwardMapper;
import com.hirenest.ai.model.Award;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.repository.AwardRepository;
import com.hirenest.ai.service.AwardService;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AwardServiceImpl implements AwardService {

    private final AwardRepository awardRepository;
    private final AwardMapper awardMapper;
    private final ResumeService resumeService;


    @Override
    public AwardResponse createAward(Long resumeId, Long candidateId, AwardRequest request) {
        Resume resume= resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        Award award = toEntity(resumeId, request);
        Award saved = awardRepository.save(award);
        return awardMapper.toResponse(saved);
    }

    @Override
    public List<AwardResponse> getAwardDetails(Long awardId) {
        return awardRepository.findByResume_IdOrderByDisplayOrderAsc(awardId)
                .stream()
                .map(awardMapper::toResponse)
                .toList();
    }

    @Override
    public AwardResponse updateAward(Long awardId, Long resumeId, Long candidateId, AwardRequest request) {
        Award award = getAwardEntity(awardId);
        assertOwner(award.getResume(), candidateId);
        Award update=awardRepository.save(awardMapper.toUpdate(award, request));
        return awardMapper.toResponse(update);
    }

    @Override
    public void deleteAward(Long awardId, Long resumeId, Long candidateId) {
        Award award = getAwardEntity(awardId);
        assertOwner(award.getResume(), candidateId);
        awardRepository.delete(award);
    }

    @Override
    public Award getAwardEntity(Long awardId) {
        return awardRepository.findById(awardId)
                .orElseThrow(
                        () -> new NotFound("Awards Details Deleted Successfully..")
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found");
        }
    }

    private Award toEntity(Long resumeId, AwardRequest request){
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }

        return Award.builder()
                .resume(resume)
                .title(request.getTitle())
                .issuer(request.getIssuer())
                .awardDate(request.getAwardDate())
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }
}
