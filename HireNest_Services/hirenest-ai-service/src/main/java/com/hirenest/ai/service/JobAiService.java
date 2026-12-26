package com.hirenest.ai.service;

import com.hirenest.ai.client.GeminiClient;
import com.hirenest.ai.dto.request.JobDescriptionRequest;
import com.hirenest.ai.dto.request.SalaryRangeRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import com.hirenest.ai.dto.response.SalaryRangeResponses;
import com.hirenest.ai.prompts.JobAiPrompts;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobAiService {

    private final GeminiClient geminiClient;
    private final JobAiPrompts jobAiPrompts;

    public AiTextResponse generateJobDescription(JobDescriptionRequest request) throws Exception {
        String prompt = jobAiPrompts.GENERATE_JOB_DESCRIPTION
                .formatted(request.getTitle(),
                        request.getSkills() != null
                                ? String.join(", ", request.getSkills())
                                : "Skill Not specified",
                        request.getExperiencedLevel() != null
                                ? request.getExperiencedLevel()
                                : "getExperienced Level Not specified",
                        request.getJobType() != null
                                ? request.getJobType()
                                : "Job Type Not specified",
                        request.getWorkMode() != null
                                ? request.getWorkMode()
                                : "Work Mode Not specified",
                        request.getCategory() != null
                                ? request.getCategory()
                                : "Category Not specified",
                        request.getAdditionalContext() != null
                                ? request.getAdditionalContext()
                                : "Additional Context Not specified"
                );
        return AiTextResponse.builder()
                .content(geminiClient.generateText(
                        jobAiPrompts.SYSTEM_PROMPT,
                        prompt
                ))
                .build();
    }

    public AiTextResponse generateJobRequirements(String title, String category) throws Exception {
        String prompt = jobAiPrompts.GENERATE_JOB_REQUIREMENTS.formatted(
            title, category
        );
        return AiTextResponse.builder()
                .content(geminiClient.generateText(
                        jobAiPrompts.SYSTEM_PROMPT,
                        prompt
                ))
                .build();
    }

    public SalaryRangeResponses suggestSalaryRange(SalaryRangeRequest request) throws Exception {
        String prompt = jobAiPrompts.SUGGEST_SALARY_RANGE
                .formatted(
                        request.getTitle(),
                        request.getSkills() != null
                                ? String.join(", ", request.getSkills())
                                : "Skill Not specified",
                        request.getExperienceLevel() != null
                                ? request.getExperienceLevel()
                                : "MID",
                        request.getJobType() != null
                                ? request.getJobType()
                                : "Full Time",
                        request.getLocation() != null
                                ? request.getLocation()
                                : "India"
                );
        return geminiClient.generateJson(
                jobAiPrompts.SYSTEM_PROMPT,
                prompt,
                SalaryRangeResponses.class
        );
    }

    public AiTextResponse generateJobResponsibilities(String title, String category ) throws Exception {
        String prompt = jobAiPrompts.GENERATE_JOB_RESPONSIBILITIES.formatted(
            title, category
        );

        return AiTextResponse.builder()
                .content(geminiClient.generateText(
                        jobAiPrompts.SYSTEM_PROMPT,
                        prompt
                ))
                .build();
    }

    public AiTextResponse generateJobBenefits(String title, String category, String jobType) throws Exception {
        String prompt = jobAiPrompts.GENERATE_JOB_BENEFITS
                .formatted(
                        title,
                        category != null ? category : "General",
                        jobType != null ? jobType : "Full Type"
                );

        return AiTextResponse.builder()
                .content(
                        geminiClient.generateText(
                                jobAiPrompts.SYSTEM_PROMPT,
                                prompt
                        )
                )
                .build();
    }

    public AiTextResponse generateSkillsForJobs(String jobTitle, String description) throws Exception{
        String prompt = jobAiPrompts.GENERATE_SKILLS_FOR_JOB
                .formatted(
                        jobTitle,
                        description
                );

        return AiTextResponse.builder()
                .content(
                        geminiClient.generateText(
                                jobAiPrompts.SYSTEM_PROMPT,
                                prompt
                        )
                )
                .build();
    }


}
