package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.SavedJobRequest;
import com.hirenest.ai.dto.response.SavedJobResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.SavedJobMapper;
import com.hirenest.ai.model.SavedJob;
import com.hirenest.ai.repository.SavedJobRepository;
import com.hirenest.ai.service.SavedJobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SavedJobServiceImpl implements SavedJobService {

    private final SavedJobRepository savedJobRepository;

    @Override
    public SavedJobResponse saveJob(Long candidateId, SavedJobRequest request) throws Exception {
        if (isSaved(candidateId, request.getJobId())){
            throw new Exception("Job Already Saved");
        }

        SavedJob savedJob = SavedJob.builder()
                .candidateId(candidateId)
                .jobId(request.getJobId())
                .build();
        savedJob= savedJobRepository.save(savedJob);
        return SavedJobMapper.toResponse(savedJob);
    }

    @Override
    public void unSavedJob(Long candidateId, Long savedJobId) throws Exception {
        SavedJob savedJob = savedJobRepository.findById(savedJobId)
                .orElseThrow(
                        () -> new NotFound("Job Not Found")
                );
        if (!savedJob.getCandidateId().equals(candidateId)){
            throw new Exception("Job Not Saved");
        }
        savedJobRepository.delete(savedJob);
    }

    @Override
    public List<SavedJobResponse> getSavedJobs(Long candidateId) {
        return savedJobRepository.findByCandidateId(candidateId)
                .stream()
                .map(SavedJobMapper::toResponse)
                .toList();
    }

    @Override
    public boolean isSaved(Long candidateId, Long jobId) {
        return savedJobRepository.existsByCandidateIdAndJobId(candidateId,jobId);
    }
}
