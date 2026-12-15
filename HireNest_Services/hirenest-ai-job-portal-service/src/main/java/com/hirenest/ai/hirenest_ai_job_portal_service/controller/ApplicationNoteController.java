package com.hirenest.ai.hirenest_ai_job_portal_service.controller;

import com.hirenest.ai.dto.request.ApplicationNoteRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.ApplicationNoteResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.service.ApplicationNoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/app-note")
@RequiredArgsConstructor
public class ApplicationNoteController {

    private final ApplicationNoteService noteService;

    @PostMapping("/{applicationId}/add")
    public ResponseEntity<ApplicationNoteResponse> addNote(
            @PathVariable Long applicationId,
            @RequestHeader("X-User-Id") Long employerId,
            @RequestBody @Valid ApplicationNoteRequest request
            ) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        noteService.addNote(
                                applicationId,
                                employerId,
                                request)
                );
    }

    @GetMapping
    public ResponseEntity<List<ApplicationNoteResponse>> getNoteByApplication(
            @PathVariable Long applicationId,
            @RequestHeader("X-User-Id") Long employerId
    ){
        return ResponseEntity.ok(
                noteService.getNoteByApplication(
                        applicationId,
                        employerId
                )
        );
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<APIResponse> deleteNote(
            @PathVariable Long applicationId,
            @PathVariable Long noteId,
            @RequestHeader("X-User-Id") Long employeeId
    ) throws Exception {
        noteService.deleteNote(applicationId,noteId, employeeId);
        return ResponseEntity.ok(new APIResponse("Note Deleted Successfully", true));
    }

}
