package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.JobSkillRequest;
import com.hirenest.ai.dto.response.JobSkillResponse;
import com.hirenest.ai.exception.ExistException;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.JobSkillMapper;
import com.hirenest.ai.model.JobSkill;
import com.hirenest.ai.repository.JobSkillRepository;
import com.hirenest.ai.service.JobSkillService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class JobSkillServiceImpl implements JobSkillService {

    private final JobSkillRepository jobSkillRepository;

    @Override
    public JobSkillResponse createSkill(JobSkillRequest jobSkillRequest) {
    if (jobSkillRepository.existsByName(jobSkillRequest.getName())){
            throw new ExistException("Job Skill already Exist.."+ jobSkillRequest.getName());
    }

        JobSkill jobSkill = JobSkillMapper.toEntity(jobSkillRequest);
        JobSkill saved = jobSkillRepository.save(jobSkill);
        return JobSkillMapper.toResponse(saved);
    }

    @Override
    public List<JobSkillResponse> getAllSkills() {
        return jobSkillRepository.findAll()
                .stream()
                .map(JobSkillMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public JobSkillResponse getSkillsById(Long id) {
        JobSkill jobSkill = jobSkillRepository.findById(id)
                .orElseThrow(
                        () -> new NotFound("Job Skill Not Found")
                );
        return JobSkillMapper.toResponse(jobSkill);
    }

    @Override
    public JobSkillResponse updateSkill(Long id, JobSkillRequest request) {
        JobSkill jobSkill = jobSkillRepository.findById(id)
                .orElseThrow(
                        () -> new NotFound("Job Skill Not Found")
                );
       if (!jobSkill.getName().equals(request.getName()) &&
               jobSkillRepository.existsByName(jobSkill.getName())
       ){
           throw new ExistException("Skill already Exist");
       }
       JobSkill  updateSkill = JobSkillMapper.updateEntity(jobSkill, request);
        return JobSkillMapper.toResponse(updateSkill);
    }

    @Override
    public void deleteSkill(Long id) {
        JobSkill jobSkill = jobSkillRepository.findById(id)
                .orElseThrow(
                        () -> new NotFound("Job Skill Not Found")
                );
        jobSkill.setActive(false);
        jobSkillRepository.deleteById(id);
    }

    @Override
    public Set<JobSkill> getSkillsByIds(Set<Long> ids) {
        Set<JobSkill> jobSkill = new HashSet<>(jobSkillRepository.findAllById(ids));
        return jobSkill;
    }


}
