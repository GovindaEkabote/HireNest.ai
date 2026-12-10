package com.hirenest.ai.service;


import com.hirenest.ai.dto.request.LanguageRequest;
import com.hirenest.ai.dto.response.LanguageResponse;
import com.hirenest.ai.model.Language;

import java.util.List;

public interface LanguageService {

    LanguageResponse addLanguage(Long resumeId,
                                 Long candidateId,
                                 LanguageRequest request);

    List<LanguageResponse> getLanguageDetails(Long languageId);

    LanguageResponse updateLanguage(
            Long languageId,
            Long resumeId,
            Long candidateId,
            LanguageRequest request
    );

    void deleteLanguage(Long languageId,Long resumeId,
                        Long candidateId);

    Language getLanguageEntity(Long languageId);
}
