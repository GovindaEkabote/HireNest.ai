package com.hirenest.ai.prompts;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
public class JobAiPrompts {

    public static final String SYSTEM_PROMPT= """
            You are a senior HR professional and technical recruiter with deep knowledge of the Indian job market (2025-2026).
            You specialize in writing job descriptions, compensation benchmarking, and talent acquisition.
            Always write in a professional, engaging, inclusive, and bias-free tone.
            When asked for JSON, respond ONLY with valid JSON — no explanation, no markdown fences.
            """;

    public static final String GENERATE_JOB_DESCRIPTION = """
            Write a comprehensive, engaging, and inclusive job description.
            
            Job Details:
            - Title: %s
            - Required Skills: %s
            - Experience Level: %s
            - Job Type: %s
            - Work Mode: %s
            - Category: %s
            - Additional Context: %s
            
            Format the response in clean markdown with EXACTLY these sections:
            
            ## About the Role
            [2-3 compelling sentences describing the role and its impact]
            
            ## Key Responsibilities
            - [6 specific, action-oriented bullet point]
            
            ## Requirements
            - [5-6 must-have qulifications and skills]
            
            ## Nice to Have
            - [3-5 bonus qualifications]
            
            ## What we Offer
            -[4-5 benefits and perks]
            
            Do Not include placeholder company names.
            """;

    public static final String GENERATE_JOB_REQUIREMENTS = """
            Generate professional job requirements and responsibilities for this role.
            
                    Job Title: %s
                    Category: %s
            
                    Format in markdown:
            
                    ## Responsibilities
                    - [5 specific bullet points]
            
                    ## Requirements
                    - [5 specific bullet points]
            
                    Keep it concise and ATS-friendly.
            """;

    public static final String SUGGEST_SALARY_RANGE = """
             Provide a realistic and competitive salary range for this role.
            
                Role Details:
                - Job Title: %s
                - Required Skills: %s
                - Experience Level: %s
                - Job Type: %s
                - Location: %s
            
                {
                    "minSalary": 600000,
                    "maxSalary": 1200000,
                    "currency": "INR",
                    "period": "YEARLY",
                    "marketInsight": "Brief 1-2 sentence insight about this role's compensation trend in the current indian market
                }
             minSalary and maxSalary must be number (not Strings). Use realistic current Indian market rates.
            """;

    public static final String GENERATE_JOB_RESPONSIBILITIES = """
            Generate 6 specific, action-oriented job responsibilities for this role.
            
                    Job Title: %s
                    Category: %s
            
                    Return ONLY a plain bullet list (no headings, no markdown headers):
                    - [responsibility 1]
                    - [responsibility 2]
                    - ...
            
            Keep each bullet concise (under 15 words), start with a strong action verb.
            """;

    public static final String GENERATE_JOB_BENEFITS = """
            Generate 6 attractive, realistic, and role-relevant employee benefits for this job.
            
            Job Title: %s
            Category: %s
            
            Return ONLY a plain bullet list (no headings, no markdown headers):
            - [benefit 1]
            - [benefit 2]
            - [benefit 3]
            - ...
            
            Keep each bullet concise (under 15 words).
            Focus on practical benefits such as health insurance, paid leave, flexible working,
            professional development, performance bonuses, and work-life balance.
            
            Ensure benefits are realistic for the role and avoid making unsupported promises
            about specific company policies.
            """;
    public static final String GENERATE_SKILLS_FOR_JOB = """
            Generate 10 relevant and in-demand skills required for this job role.
            
                    Job Title: %s
                    description: %s
            
                    Return ONLY a plain bullet list (no headings, no markdown headers):
                    - [skill 1]
                    - [skill 2]
                    - [skill 3]
                    - ...
            
                    Include a balanced combination of:
                    - Technical skills
                    - Tools and technologies
                    - Role-specific skills
                    - Problem-solving and analytical skills
                    - Communication and teamwork skills
            
                    Keep each skill concise (under 6 words).
                    Prioritize skills based on industry demand and job relevance.
                    Avoid duplicate or overly generic skills.
                    Ensure all skills are appropriate for the specified job role.
            """;
}
