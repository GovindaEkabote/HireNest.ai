package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.SavedJobRequest;
import com.hirenest.ai.dto.response.SavedJobResponse;

import java.util.List;

public interface SavedJobService {

    SavedJobResponse saveJob(Long candidateId, SavedJobRequest request) throws Exception;
    void unSavedJob(Long candidateId, Long savedJobId) throws Exception;
    List<SavedJobResponse> getSavedJobs(Long candidateId);
    boolean isSaved(Long candidateId, Long jobId);
}
