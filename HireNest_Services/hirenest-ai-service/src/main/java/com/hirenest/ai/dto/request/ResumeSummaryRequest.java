package com.hirenest.ai.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ResumeSummaryRequest {

    private String targetJobTitle;
    private List<WorkExperiences> workExperiences;
    private List<String> skills;
    private List<EducationInfo> educationInfos;
    private Integer yearOfExperience;

    @Data
    public static class WorkExperiences{
        private String jobTitle;
        private String company;
        private String description;
    }

    @Data
    public static class EducationInfo{
        private String degree;
        private String fieldOfStudy;
        private String institutionName;
    }

}
