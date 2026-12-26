package com.hirenest.ai.service;


import com.hirenest.ai.client.GeminiClient;
import com.hirenest.ai.dto.request.ResumeImprovementRequest;
import com.hirenest.ai.dto.request.ResumeSummaryRequest;
import com.hirenest.ai.dto.request.WorkExperienceBulletRequest;
import com.hirenest.ai.dto.request.CareerFeedbackRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import com.hirenest.ai.dto.response.ResumeImprovementResponse;
import com.hirenest.ai.dto.response.WorkExperienceBulletResponse;
import com.hirenest.ai.dto.response.CareerFeedbackResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeAiServices {

    private final GeminiClient geminiClient;

    private static final String INSTRUCTOR_PROMPT= """
            You are a senior resume writer and career coach with 15+ years of experience in the Indian tech job market.
                You specialize in ATS-optimized resumes, career coaching, and professional branding.
                Always be specific and results-oriented. Never use generic phrases like "hard-working", "team player", or "passionate".
                When asked for JSON, respond ONLY with valid JSON - no explanation, no markdown fences.
            """;

    private static final String RESUME_SYSTEM_PROMPT= """
            Write a compelling professional summary for a resume.
            
            Candidate Profile:
            - Target Job Title: %s
            - Years of Experience: %d
            - Work Experience: %s
            - Key Skills: %s
            - Education: %s
            
            Write a 3-4 sentence professional summary that:
            1. Opens with seniority level and area of expertise
            2. Highlights 2-3 key achievements or strengths with impact
            3. Mentions specific technical skills relevant to the target role
            4. Ends with a value proposition or career goal
            
            Rules:
            - Write in first person (no "I" at the start)
            - Be specific and results-oriented
            - Keep it under 80 words
            - Make it ATS-friendly
            """;

    private static final String WORK_EXPERIENCE_BULLET_PROMPT="""
            ransform this work experience into powerful, ATS-friendly resume bullet points.
                Role: %s at %s
                Raw Description: %s
                Achievements/Hints: %s
                
                Generate exactly 4-5 bullet points that:
                1. Start with strong action verbs (Developed, Led, Implemented, Architected, Optimized, Reduced, Increased, Delivered, Built, Designed)
                2. Include quantifiable metrics where possible (percentages, numbers, time saved)
                3. Highlight business impact and technical achievements
                4. Are concise (under 20 words each)
                5. Are ATS-friendly with relevant keywords
            
                {
                  "bullets": ["bullet point 1", "bullet point 2", "bullet point 3", "bullet point 4", "bullet point 5"]
                }
        """;

    public AiTextResponse generateProfessionalSummary(ResumeSummaryRequest request) throws Exception {
        System.out.println("GENERATE SUMMARY SERVICE EXECUTED");
        System.out.println("TARGET JOB: " + request.getTargetJobTitle());
        System.out.println("EXPERIENCE: " + request.getYearOfExperience());
        System.out.println("SKILLS: " + request.getSkills());

        String experiences = request.getWorkExperiences() != null
                ? request.getWorkExperiences().stream()
                .map(e -> e.getJobTitle() + " at " + e.getCompany()
                        + (e.getDescription() != null && !e.getDescription().isBlank()
                        ? " : " + e.getDescription()
                        : ""))
                .collect(Collectors.joining("; "))
                : "Not Provided";


        String skills = request.getSkills() != null && !request.getSkills().isEmpty()
                ? String.join(", ", request.getSkills())
                : "Skills Not Provided";


        String education = request.getEducationInfos() != null
                && !request.getEducationInfos().isEmpty()
                ? request.getEducationInfos().stream()
                .map(edu -> edu.getDegree()
                        + (edu.getFieldOfStudy() != null
                        ? " in " + edu.getFieldOfStudy() : "")
                        + (edu.getInstitutionName() != null
                        ? " at " + edu.getInstitutionName() : ""))
                .collect(Collectors.joining("; "))
                : "Education Details Not Provided";

        String prompts = RESUME_SYSTEM_PROMPT.formatted(
                request.getTargetJobTitle() != null ? request.getTargetJobTitle() : "Software Engineer",
                request.getYearOfExperience() != null ? request.getYearOfExperience() : 0,
                experiences,
                skills,
                education
        );

        return AiTextResponse.builder()
                .content(geminiClient.generateText(INSTRUCTOR_PROMPT,prompts))
                .build();
    }

    public WorkExperienceBulletResponse generateWorkExperienceBulletResponse(WorkExperienceBulletRequest request) throws Exception {

        String prompts = WORK_EXPERIENCE_BULLET_PROMPT.formatted(
                request.getJobTitle(),
                request.getCompanyDetails() != null ? request.getCompanyDetails() : "The Company",
                request.getRewDescription(),
                request.getAchievementsHint() != null ? request.getAchievementsHint() : "None"
        );
        return geminiClient.generateJson(
                INSTRUCTOR_PROMPT,
                prompts,
                WorkExperienceBulletResponse.class
        );
    }

    public CareerFeedbackResponse getCareerFeedback(CareerFeedbackRequest request) throws Exception {
        String prompt = """
        Evaluate the resume from three perspectives:
        1. An experienced technical recruiter screening candidates.
        2. A hiring manager evaluating skills, experience, and role suitability.
        3. An ATS system evaluating resume structure, keywords, and job relevance.

        Target Job Title (if provided): %s

        Resume Content:
        %s

        Return the report using the following JSON structure:

        {
            "profileStrength": 65,
            "shortlistingIssues": [
                "Specific reason why recruiters might reject or overlook this profile",
                "Another significant shortlisting concern",
                "Third specific concern"
            ],
            "improvements": [
                {
                    "section": "Summary | Experience | Education | Projects | Skills | Certifications | General",
                    "issue": "What specifically is weak, missing, unclear, or ineffective in this section",
                    "action": "A concrete step the candidate should take to fix the issue",
                    "priority": "HIGH | MEDIUM | LOW",
                    "suggestion": "A practical example of how to improve this section using the candidate's actual experience and skills"
                }
            ],
            "targetJobs": [
                {
                    "jobTitle": "Recommended Job Title",
                    "reason": "Why this role suits the candidate's existing skills, experience, and qualifications",
                    "skillMatch": "HIGH | MEDIUM | LOW"
                }
            ],
            "overallSummary": "2-3 sentences of honest, encouraging career advice highlighting the candidate's strengths, biggest weaknesses, and most important next step."
        }

        Evaluation Rules:

        1. PROFILE STRENGTH:
           - Return an integer between 0 and 100.
           - Evaluate overall job market readiness, technical skills, work experience,
             measurable achievements, projects, education, and resume presentation.
           - 0-30: Significant gaps; major improvements required.
           - 31-50: Below average; several important improvements needed.
           - 51-70: Moderate; competitive for selected roles with improvements.
           - 71-85: Strong; competitive for relevant positions.
           - 86-100: Excellent; highly competitive profile.
           - Base the score on actual resume evidence, not assumptions.

        2. SHORTLISTING ISSUES:
           - Return 3-5 specific and realistic reasons recruiters might reject the resume.
           - Identify issues such as weak professional summaries, missing technical keywords,
             unclear responsibilities, lack of measurable achievements, insufficient project details,
             employment gaps (only when evident), or mismatch with the target role.
           - Focus on issues that directly affect interview shortlisting.
           - Avoid generic feedback.

        3. IMPROVEMENTS:
           - Return 4-6 actionable recommendations.
           - Sort recommendations by priority: HIGH, MEDIUM, then LOW.
           - Identify the exact resume section and explain what needs improvement.
           - Provide a concrete action and an example suggestion.
           - Mention actual technologies, tools, programming languages, frameworks,
             methodologies, or achievements wherever relevant.
           - Do not invent skills, responsibilities, certifications, or achievements.
           - If metrics are missing, suggest adding genuine measurable results rather than
             fabricating percentages or numbers.
           - Keep recommendations realistic and achievable.

        4. TARGET JOBS:
           - Return 3-5 realistic job titles based on the candidate's current skills,
             experience, qualifications, and career level.
           - If a target job title is provided, explicitly consider the candidate's suitability
             for that position.
           - Recommend adjacent roles when the candidate has transferable skills.
           - Do not recommend senior or specialized positions without sufficient evidence.
           - HIGH: Strong alignment with demonstrated skills and experience.
           - MEDIUM: Partial alignment; some additional skills or experience may be required.
           - LOW: Limited alignment; significant skill development is needed.

        5. OVERALL SUMMARY:
           - Write exactly 2-3 concise sentences.
           - Highlight the candidate's strongest professional selling point.
           - Clearly identify the biggest obstacle to getting shortlisted.
           - Provide the most important next step for career improvement.
           - Be honest, constructive, and encouraging.

        6. ACCURACY AND RELIABILITY:
           - Evaluate only information explicitly available in the resume.
           - Never assume missing skills, experience, qualifications, or achievements.
           - Distinguish between information that is missing from the resume and skills
             the candidate genuinely does not possess.
           - Do not penalize candidates for information that cannot be determined.
           - If the resume content is insufficient, provide appropriately qualified feedback.
           - If no target job title is provided, evaluate general job market readiness
             and recommend suitable roles based on the resume.
           - Avoid repeating the same issue across multiple recommendations.
           - Make every recommendation specific to the candidate's actual profile.

        OUTPUT REQUIREMENTS:
           - Return ONLY a valid JSON object.
           - Do not include Markdown code fences or additional explanations.
           - Include all five required top-level keys.
           - Ensure profileStrength is an integer.
           - Ensure shortlistingIssues contains 3-5 items.
           - Ensure improvements contains 4-6 objects.
           - Ensure targetJobs contains 3-5 objects.
           - Use only the specified priority and skillMatch values.
           - Use double quotes for JSON keys and string values.
           - Do not include trailing commas or comments.
           - Ensure the response can be parsed directly using a JSON parser.
        """.formatted(
                request.getTargetJobTitle() != null
                        ? request.getTargetJobTitle()
                        : "Not Specified",
                request.getResumeContent()
        );
        return geminiClient.generateJson(INSTRUCTOR_PROMPT,prompt, CareerFeedbackResponse.class);
    }

    public ResumeImprovementResponse getResumeImprovementTips(
            ResumeImprovementRequest request
    ) throws Exception {

        String prompt = """
            Analyze this resume and provide specific, actionable improvement suggestions.

            Target Job Title: %s

            Resume Content:
            %s

            Return JSON in exactly this structure:

            {
                "overallScore": 72,
                "improvements": [
                    {
                        "section": "Experience",
                        "issue": "Describe the issue",
                        "suggestion": "Provide an actionable suggestion",
                        "priority": "HIGH"
                    }
                ],
                "strengths": [
                    "Describe resume strengths"
                ],
                "summary": "Two-sentence overall assessment"
            }

            Requirements:
            - Provide 4-6 specific improvements.
            - Score must be between 0 and 100.
            - Priority must be HIGH, MEDIUM, or LOW.
            - Never return null for improvements or strengths.
            - Consider the target job title.
            - Do not invent qualifications or achievements.
            - Return valid JSON only.
            """.formatted(
                request.getTargetJobTitle() != null
                        ? request.getTargetJobTitle()
                        : "Not Specified",
                request.getResumeContent()
        );

        return geminiClient.generateJson(
                INSTRUCTOR_PROMPT,
                prompt,
                ResumeImprovementResponse.class
        );
    }


}
