package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.ApplicationNoteRequest;
import com.hirenest.ai.dto.response.ApplicationNoteResponse;

import java.util.List;

public interface ApplicationNoteService {

    ApplicationNoteResponse addNote(
            Long applicationId,
            Long employerId,
            ApplicationNoteRequest request) throws Exception;


    List<ApplicationNoteResponse> getNoteByApplication(
            Long applicationId,
            Long employerId
    );

    void deleteNote(
            Long applicationId,
            Long noteId,
            Long employerId
    ) throws Exception;

}
