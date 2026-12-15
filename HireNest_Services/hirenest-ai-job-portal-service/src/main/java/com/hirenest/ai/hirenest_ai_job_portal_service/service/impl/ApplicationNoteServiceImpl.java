package com.hirenest.ai.hirenest_ai_job_portal_service.service.impl;

import com.hirenest.ai.dto.request.ApplicationNoteRequest;
import com.hirenest.ai.dto.response.ApplicationNoteResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.mapper.ApplicationNoteMapper;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.Application;
import com.hirenest.ai.hirenest_ai_job_portal_service.model.ApplicationNote;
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
    public ApplicationNoteResponse addNote(Long applicationId, Long employerId, ApplicationNoteRequest request) throws Exception {

        Application application = applicationService.getApplicationEntity(applicationId);
        assertEmployer(application, employerId);
        ApplicationNote applicationNote = ApplicationNote.builder()
                .application(application)
                .addedByUserId(employerId)
                .content(request.getContent())
                .build();
        ApplicationNote save = applicationNoteRepository.save(applicationNote);
        return ApplicationNoteMapper.toResponse(save);
    }

    @Override
    public List<ApplicationNoteResponse> getNoteByApplication(Long applicationId, Long employerId) {

        return applicationNoteRepository.findByApplicationId(applicationId)
                .stream()
                .map(ApplicationNoteMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteNote(Long applicationId, Long noteId, Long employerId) throws Exception {
        Application application = applicationService.getApplicationEntity(applicationId);
        assertEmployer(application, employerId);

        ApplicationNote note=applicationNoteRepository.findById(noteId)
                .orElseThrow(
                        () -> new Exception("Application Note not found")
                );
        applicationNoteRepository.delete(note);

    }


    private void assertEmployer(Application application, Long employerId) throws Exception {
        if (!application.getEmployerId().equals(employerId)){
            throw new Exception("Your are not the emoloyer for this application");
        }
    }
}
