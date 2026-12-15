package com.hirenest.ai.hirenest_ai_job_portal_service.mapper;

import com.hirenest.ai.dto.response.ApplicationNoteResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.ApplicationNote;

public class ApplicationNoteMapper {


    public static ApplicationNoteResponse toResponse(ApplicationNote note){
        return ApplicationNoteResponse.builder()
                .id(note.getId())
                .addedByUserId(note.getAddedByUserId())
                .content(note.getContent())
                .createdAt(note.getCreatedAt())
                .build();
    }
}
