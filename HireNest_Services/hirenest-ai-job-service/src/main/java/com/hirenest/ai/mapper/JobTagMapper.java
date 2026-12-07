package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.response.JobTagResponse;
import com.hirenest.ai.model.JobTag;

public class JobTagMapper {

    public static JobTagResponse toResponse(JobTag jobTag){
        if (jobTag == null){
            return null;
        }
        return JobTagResponse.builder()
                .id(jobTag.getId())
                .name(jobTag.getName())
                .slug(jobTag.getSlug())
                .createdAt(jobTag.getCreatedAt())
                .build();
    }

}
