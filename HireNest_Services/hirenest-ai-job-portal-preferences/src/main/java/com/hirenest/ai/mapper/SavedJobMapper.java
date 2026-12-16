package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.response.SavedJobResponse;
import com.hirenest.ai.model.SavedJob;

public class SavedJobMapper {


    public static SavedJobResponse toResponse(SavedJob savedJob){

        return SavedJobResponse.builder()
                .id(savedJob.getId())
                .candidateId(savedJob.getCandidateId())
                .jobId(savedJob.getJobId())
                .saveAt(savedJob.getSavedAt())
                .build();
    }
}
