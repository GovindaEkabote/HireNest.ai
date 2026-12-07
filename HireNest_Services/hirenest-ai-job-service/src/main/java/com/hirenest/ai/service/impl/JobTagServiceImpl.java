package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.JobTagRequest;
import com.hirenest.ai.dto.response.JobTagResponse;
import com.hirenest.ai.exception.ExistException;
import com.hirenest.ai.model.JobTag;
import com.hirenest.ai.repository.JobTagRepository;
import com.hirenest.ai.service.JobTagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobTagServiceImpl implements JobTagService {

    private final JobTagRepository jobTagRepository;

    @Override
    public JobTagResponse createTab(JobTagRequest request) {
        if (jobTagRepository.existsByName(request.getName())){
            throw new ExistException("Tag Name Already Exist");
        }
        String slug = generateUniqueSlug(request.getName());
        JobTag jobTag = JobTag.builder()
                .name(request.getName())
                .slug(slug)
                .build();
        JobTag saved = jobTagRepository.save(jobTag);
        return toResponse(saved);
    }

    @Override
    public List<JobTagResponse> getAllTags() {
        return jobTagRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public JobTagResponse getById(Long id) {
        JobTag jobTag = getTagEntityById(id);
        return toResponse(jobTag);
    }

    @Override
    public JobTagResponse updateTag(Long id, JobTagRequest request) {
        JobTag jobTag = getTagEntityById(id);
        if (!jobTag.getName().equals(request.getName()) &&
                jobTagRepository.existsByName(jobTag.getName())){
            throw new ExistException("Tag Name already Exist");
        }
        jobTag.setName(request.getName());

        JobTag updatedTag = jobTagRepository.save(jobTag);

        return toResponse(updatedTag);
    }

    @Override
    public void deleteTag(Long id) {
       JobTag jobTag = getTagEntityById(id);
        jobTagRepository.delete(jobTag);
    }

    @Override
    public JobTag getTagEntityById(Long id) {
        return jobTagRepository.findById(id)
                .orElseThrow(
                        () -> new ExistException("Tag not found")
                );
    }

    @Override
    public Set<JobTag> getTagsByIds(Set<Long> ids) {
        return new HashSet<>(jobTagRepository.findAllById(ids));
    }

    private String generateUniqueSlug(String name) {

        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]+", "-");

        if (base.isBlank()) {
            throw new IllegalArgumentException(
                    "Company name cannot generate a valid slug");
        }

        if (!jobTagRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;

        while (jobTagRepository.existsBySlug(
                base + "-" + counter)) {
            counter++;
        }

        return base + "-" + counter;
    }

    private JobTagResponse toResponse(JobTag jobTag){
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
