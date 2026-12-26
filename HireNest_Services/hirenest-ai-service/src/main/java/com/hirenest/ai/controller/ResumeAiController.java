package com.hirenest.ai.controller;


import com.hirenest.ai.dto.request.CareerFeedbackRequest;
import com.hirenest.ai.dto.request.ResumeImprovementRequest;
import com.hirenest.ai.dto.request.ResumeSummaryRequest;
import com.hirenest.ai.dto.request.WorkExperienceBulletRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import com.hirenest.ai.dto.response.CareerFeedbackResponse;
import com.hirenest.ai.dto.response.ResumeImprovementResponse;
import com.hirenest.ai.dto.response.WorkExperienceBulletResponse;
import com.hirenest.ai.service.ResumeAiServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai/resume")
@RequiredArgsConstructor
public class ResumeAiController {

    private final ResumeAiServices resumeAiServices;

    @PostMapping("/summary")
    public ResponseEntity<AiTextResponse> generateSummary(
            @RequestHeader(value = "X-User-Id", required = false) String userId,
            @RequestBody ResumeSummaryRequest request
            ) throws Exception {

        AiTextResponse response = resumeAiServices.generateProfessionalSummary(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/work-experience")
    public ResponseEntity<WorkExperienceBulletResponse> workExperienceBulletResponseResponseEntity(
            @RequestBody WorkExperienceBulletRequest request
    ) throws Exception {
        WorkExperienceBulletResponse response = resumeAiServices.generateWorkExperienceBulletResponse(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/improvement-tips")
    public ResponseEntity<ResumeImprovementResponse> resumeImprovementResponseResponseEntity(
            @RequestBody ResumeImprovementRequest request
    ) throws Exception {
        ResumeImprovementResponse response = resumeAiServices.getResumeImprovementTips(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/career-feedback")
    public ResponseEntity<CareerFeedbackResponse> careerFeedbackResponseResponseEntity(
            @RequestBody CareerFeedbackRequest request
    ) throws Exception {
        CareerFeedbackResponse response = resumeAiServices.getCareerFeedback(request);
        return ResponseEntity.ok(response);
    }

}
