package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.JobCategoryRequest;
import com.hirenest.ai.dto.response.JobCategoryResponse;
import com.hirenest.ai.exception.ExistException;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.JobCategoryMapper;
import com.hirenest.ai.model.JobCategory;
import com.hirenest.ai.repository.JobCategoryRepository;
import com.hirenest.ai.service.JobCategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class JobCategoryServiceImpl implements JobCategoryService {

    private final JobCategoryRepository jobCategoryRepository;

    @Override
    public JobCategoryResponse createCategory(JobCategoryRequest request) {

        if (jobCategoryRepository.existsByName(request.getName())){
            throw new ExistException("Category Name already Exists");
        }
        JobCategory parent= null;
        if (request.getParentId() != null){
            parent = getCategoryEntityById(request.getParentId());
        }
        String slug = generateUniqueSlug(request.getName());

        JobCategory category = JobCategory.builder()
                .name(request.getName())
                .description(request.getDescription())
                .active(true)
                .slug(slug)
                .iconUrl(request.getIconUrl())
                .parent(parent)
                .build();
        JobCategory saved = jobCategoryRepository.save(category);
        return JobCategoryMapper.toCategoryResponse(saved, true);
    }

    @Override
    public List<JobCategoryResponse> getAllCategories() {

        return jobCategoryRepository.findByActiveTrue()
                .stream()
                .map(c -> JobCategoryMapper.toCategoryResponse(c, false))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public JobCategoryResponse getCategoryById(Long id) {
        JobCategory category = getCategoryEntityById(id);
        return JobCategoryMapper.toCategoryResponse(category,true);
    }

    @Override
    public JobCategoryResponse updateCategory(
            Long id, JobCategoryRequest request) throws Exception {
        JobCategory category = getCategoryEntityById(id);
        if (category.getName().equals(request.getName()) &
            jobCategoryRepository.existsByName(request.getName())){
            throw new ExistException("Category name already Exist, choose different name");
        }
        JobCategory parent=null;
        if (request.getParentId().equals(id)){
            if (request.getParentId().equals(id)){
                throw new Exception("A category be");
            }
            parent=getCategoryEntityById(request.getParentId());
        }
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setIconUrl(request.getIconUrl());
        category.setParent(parent);
        JobCategory updated=jobCategoryRepository.save(category);
        return JobCategoryMapper.toCategoryResponse(updated,true);
    }

    @Override
    public void deleteCategory(Long id) {
        JobCategory category = getCategoryEntityById(id);
        category.setActive(false);
        jobCategoryRepository.save(category);
    }

    @Override
    public JobCategory getCategoryEntityById(Long id) {

        return jobCategoryRepository.findById(id)
                .orElseThrow(
                        () -> new NotFound("Job Category Not Found")
                );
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

        if (!jobCategoryRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;

        while (jobCategoryRepository.existsBySlug(
                base + "-" + counter)) {
            counter++;
        }

        return base + "-" + counter;
    }


}
