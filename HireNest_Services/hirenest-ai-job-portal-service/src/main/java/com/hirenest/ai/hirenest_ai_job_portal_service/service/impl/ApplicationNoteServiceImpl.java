package com.hirenest.ai.hirenest_ai_job_portal_service.service.impl;

import com.hirenest.ai.dto.request.ApplicationNoteRequest;
import com.hirenest.ai.dto.response.ApplicationNoteResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.Application;
import com.hirenest.ai.hirenest_ai_job_portal_service.repository.ApplicationNoteRepository;
import com.hirenest.ai.hirenest_ai_job_portal_service.service.ApplicationNoteService;
import com.hirenest.ai.hirenest_ai_job_portal_service.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ApplicationNoteServiceImpl implements ApplicationNoteService {

    private final ApplicationNoteRepository applicationNoteRepository;
    private final ApplicationService applicationService;

    @Override
    public ApplicationNoteResponse addNote(Long applicationId, Long employerId, ApplicationNoteRequest request) {

        Application application = applicationService.getApplicationEntity(applicationId);
//        assertEmployer()  14:43
        return null;
    }

    @Override
    public List<ApplicationNoteResponse> getNoteByApplication(Long applicationId, Long employerId) {
        return List.of();
    }

    @Override
    public void deleteNote(Long applicationId, Long noteId, Long employerId) {

    }
}
