package com.hirenest.ai.service;

import com.hirenest.ai.client.GeminiClient;
import com.hirenest.ai.dto.request.CoverLetterRequest;
import com.hirenest.ai.dto.request.ScreeningScoreRequest;
import com.hirenest.ai.dto.request.SkillsGapRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import com.hirenest.ai.dto.response.ScreeningScoreResponse;
import com.hirenest.ai.dto.response.SkillsGapResponse;
import com.hirenest.ai.prompts.ApplicationAiServicePrompt;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationAiService {

    private final GeminiClient geminiClient;
    private final ApplicationAiServicePrompt applicationAiServicePrompt;

    public AiTextResponse generateCoverLetter(CoverLetterRequest request) throws Exception {

        String skills = request.getCandidateSkills() != null
                ? String.join(
                        ", ",
                request.getCandidateSkills())
                :
                "Not Provided";

        String experience = request.getCandidateExperience() != null
                ? String.join(
                ", ",
                request.getCandidateExperience())
                :
                "Not Provided";

        String prompt = ApplicationAiServicePrompt.COVER_LETTER_PROMPT
                .formatted(
                    request.getJobTitle(),
                    request.getJobDescription() != null ? request.getJobDescription() : "Not Provided",
                        request.getTargetCompanyName() != null ? request.getTargetCompanyName() : "Not Provided",
                        request.getCandidateName(),
                        request.getCandidateSummary()  != null ? request.getCandidateSummary() : "Not Provided",
                        skills,
                        experience
                );
        return AiTextResponse.builder()
                .content(
                        geminiClient.generateText(
                                ApplicationAiServicePrompt.SYSTEM_PROMPT,
                                prompt
                        )
                )
                .build();
    }

    public ScreeningScoreResponse scoreCandidate(ScreeningScoreRequest request) throws Exception {
        String requireSkills = request.getRequiresSkills() != null
                ? String.join(", ", request.getRequiresSkills()) : "Not Provided";
        String candidateSkills = request.getCandidateSkills() != null
                ? String.join(", ", request.getCandidateSkills()) : "Not Provided";
        String candidateExperience = request.getCandidateExperience() != null
                ? String.join(", ", request.getCandidateExperience()) : "Not Provided";

        String prompt = ApplicationAiServicePrompt.SCORE_CANDIDATE_PROMPT
                .formatted(
                        request.getJobTitle() != null ? request.getJobTitle() : "Not Provided",
                        request.getExperienceLevel() != null ? request.getExperienceLevel() : "Not Provided",
                        requireSkills,
                        request.getResponsibilities() != null ? request.getResponsibilities() : "Not Provided",
                        request.getCandidateSummary() != null ? request.getCandidateSummary() : "Not Provided",
                        candidateSkills,
                        candidateExperience
                );
        return geminiClient.generateJson(
                ApplicationAiServicePrompt.SYSTEM_PROMPT,
                prompt ,
                ScreeningScoreResponse.class
        );
    }

    public SkillsGapResponse analyzeSkillsGap(SkillsGapRequest request) throws Exception {
        String candidateSkills = request.getCandidateSkills() != null
                ? String.join(", ", request.getCandidateSkills()) : "Not Provided";
        String requireSkills = request.getRequiredSkills() != null
                ? String.join(", ", request.getRequiredSkills()) : "Not Provided";

        String prompt = ApplicationAiServicePrompt.SKILLS_GAP_PROMPT
                .formatted(
                        request.getJobTitle(),
                        candidateSkills,
                        requireSkills
                );
        return geminiClient.generateJson(
                ApplicationAiServicePrompt.SYSTEM_PROMPT,
                prompt ,
                SkillsGapResponse.class
        );
    }

}
