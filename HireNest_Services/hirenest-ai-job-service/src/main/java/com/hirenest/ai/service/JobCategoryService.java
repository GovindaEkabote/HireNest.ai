package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.JobCategoryRequest;
import com.hirenest.ai.dto.response.JobCategoryResponse;
import com.hirenest.ai.model.JobCategory;

import java.util.List;

public interface JobCategoryService {

    JobCategoryResponse createCategory(JobCategoryRequest request);
    List<JobCategoryResponse> getAllCategories();
    JobCategoryResponse getCategoryById(Long id);
    JobCategoryResponse updateCategory(Long id, JobCategoryRequest request) throws Exception;
    void deleteCategory(Long id);
    JobCategory getCategoryEntityById(Long id);
}
