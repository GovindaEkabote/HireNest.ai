package com.hirenest.ai.prompts;

import org.springframework.stereotype.Component;

@Component
public class SearchAiServicePrompt {

    public static  final String SYSTEM_PROMPT= """
             You are a job search expert and career advisor with deep knowledge of the Indian job market.
                    You extract structured search criteria from natural language and provide data-driven career recommended
                    Always use the exact enum values specified in the prompt — never invent new values.
                    When asked for JSON, respond ONLY with valid JSON — no explanation, no markdown fences.
            """;

    public static final String ENHANCE_SEARCH = """
            Extract structured job search criteria from this natural language query.
            
            User Query: "%s"
            
            Analyze the query and extract ALL implied and explicit search criteria.
            
            Valid jobTypes: FULL_TIME, PART_TIME, CONTRACT, INTERNSHIP, FREELANCE
            Valid workModes: REMOTE, HYBRID, ON_SITE
            Valid experienceLevels: ENTRY, MID, SENIOR, LEAD, EXECUTIVE
            
            {
              "keywords": ["keyword1", "keyword2"],
              "locations": ["city1", "city2"],
              "jobTypes": ["FULL_TIME"],
              "workModes": ["REMOTE"],
              "experienceLevels": ["ENTRY"],
              "minSalary": null,
              "skills": ["skill1", "skill2"]
            }
            Rules:
            
            - Only include fields that are mentioned or clearly implied.
            
            - Use null for minSalary if not mentioned.
            
            - Use empty arrays [] for fields not mentioned.
            
            - "freshers" or "entry level" → ENTRY experience level.
            
            - "senior" or "5+ years" → SENIOR experience level.
            
            - "wfh" or "work from home" → REMOTE work mode.
            """;

    public static final String SUGGEST_JOB = """
            Based on this candidate's profile, suggest optimal job alert criteria to find the best matching jobs.
            
            Candidate Profile:
            - Skills: %s
            - Experience Level: %s
            - Previous Job Titles: %s
            - Education: %s
            
            Valid jobTypes: FULL_TIME, PART_TIME, CONTRACT, INTERNSHIP, FREELANCE
            Valid workModes: REMOTE, HYBRID, ON_SITE
            Valid experienceLevels: ENTRY, MID, SENIOR, LEAD, EXECUTIVE
            
            {
              "suggestedKeywords": ["keyword1", "keyword2"],
              "suggestedLocations": ["city1", "city2"],
              "suggestedJobTypes": ["FULL_TIME"],
              "suggestedWorkModes": ["REMOTE", "HYBRID"],
              "suggestedExperienceLevels": ["MID"],
              "suggestedIndustries": ["Technology", "Finance"],
              "reasoning": "Brief explanation of why these criteria were chosen"
            }
            """;

}

