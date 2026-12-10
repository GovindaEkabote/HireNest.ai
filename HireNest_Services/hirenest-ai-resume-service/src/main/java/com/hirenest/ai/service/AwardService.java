package com.hirenest.ai.service;


import com.hirenest.ai.dto.request.AwardRequest;
import com.hirenest.ai.dto.request.EducationRequest;
import com.hirenest.ai.dto.response.AwardResponse;
import com.hirenest.ai.model.Award;

import java.util.List;

public interface AwardService {

    AwardResponse createAward(Long resumeId,
                              Long candidateId,
                              AwardRequest request
    );

    List<AwardResponse> getAwardDetails(Long awardId);
    AwardResponse updateAward(
            Long awardId,
            Long resumeId,
            Long candidateId,
            AwardRequest request
    );
    void deleteAward(
            Long awardId,
            Long resumeId,Long candidateId
    );
    Award getAwardEntity(Long awardId);
}
