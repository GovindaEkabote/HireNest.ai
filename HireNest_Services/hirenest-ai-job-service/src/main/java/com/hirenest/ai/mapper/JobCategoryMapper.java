package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.response.JobCategoryResponse;
import com.hirenest.ai.model.JobCategory;

import java.util.List;
import java.util.stream.Collectors;

public class JobCategoryMapper {

    public static JobCategoryResponse toCategoryResponse(
            JobCategory category, boolean includeChildren){
        if (category == null){
            return null;
        }

        List<JobCategoryResponse> responses = null;

        if (includeChildren && (category.getSubCategories() != null && !category.getSubCategories().isEmpty()))
        {
            category.getSubCategories()
                    .stream()
                    .map(sub -> toCategoryResponse(sub,false))
                    .collect(Collectors.toList());
        }

        return JobCategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .active(category.getActive())
                .iconUrl(category.getIconUrl())
                .parentId(category.getParent() != null? category.getParent().getId() : null)
                .parentName(category.getParent() != null ? category.getParent().getName() : null)
                .subCategories(responses)
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .build();
    }
}
