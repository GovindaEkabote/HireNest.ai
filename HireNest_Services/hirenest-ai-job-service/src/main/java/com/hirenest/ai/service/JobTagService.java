package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.JobTagRequest;
import com.hirenest.ai.dto.response.JobTagResponse;
import com.hirenest.ai.model.JobTag;

import java.util.List;
import java.util.Set;

public interface JobTagService {

    JobTagResponse createTab(JobTagRequest request);
    List<JobTagResponse> getAllTags();
    JobTagResponse getById(Long id);
    JobTagResponse updateTag(Long id, JobTagRequest request);
    void deleteTag(Long id);

    JobTag getTagEntityById(Long id);

    Set<JobTag> getTagsByIds(Set<Long> ids);
}
