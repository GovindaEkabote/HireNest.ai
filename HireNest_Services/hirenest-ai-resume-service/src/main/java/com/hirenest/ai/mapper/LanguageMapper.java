package com.hirenest.ai.mapper;


import com.hirenest.ai.dto.request.LanguageRequest;
import com.hirenest.ai.dto.response.LanguageResponse;
import com.hirenest.ai.model.Language;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class LanguageMapper {

    public LanguageResponse toResponse(Language language){
        if (language == null){
            return null;
        }

        return LanguageResponse.builder()
                .id(language.getId())
                .languageName(language.getLanguageName())
                .proficiency(language.getProficiency())
                .displayOrder(language.getDisplayOrder())
                .createdAt(language.getCreatedAt())
                .build();
    }

    public  Language toUpdate(Language language, LanguageRequest request){
        if (request.getLanguageName() != null){
            language.setLanguageName(request.getLanguageName());
        }
        if (request.getProficiency() != null){
            language.setProficiency(request.getProficiency());
        }
        if (request.getDisplayOrder() != null){
            language.setDisplayOrder(request.getDisplayOrder());
        }
        return language;
    }
}
