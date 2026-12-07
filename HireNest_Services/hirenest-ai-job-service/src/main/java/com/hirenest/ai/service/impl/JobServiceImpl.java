package com.hirenest.ai.service.impl;

import com.hirenest.ai.domain.JobStatus;
import com.hirenest.ai.dto.request.JobRequest;
import com.hirenest.ai.dto.request.JobSearchRequest;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.JobResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.JobMapper;
import com.hirenest.ai.model.Job;
import com.hirenest.ai.repository.JobRepository;
import com.hirenest.ai.repository.JobSpecification;
import com.hirenest.ai.service.JobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class JobServiceImpl  implements JobService {

    private final JobRepository jobRepository;
    private final JobMapper jobMapper;

    @Override
    public JobResponse createJob(Long employerId, JobRequest request) {

        // todo: Fetch company by employer id..
        Job job = jobMapper.toEntity(employerId, request);;
        Job savedJob = jobRepository.save(job);
        return convertToResponse(savedJob);
    }

    @Override
    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id).orElseThrow(
                () -> new NotFound("Job Not Found")
        );
        return convertToResponse(job);
    }

    @Override
    public List<JobResponse> getJobs(JobSearchRequest request) {
        List<Job> jobs=jobRepository.findAll(
                JobSpecification.build(request)
        );
        return jobs.stream().map(
                this::convertToResponse
        ).collect(Collectors.toList());
    }

    @Override
    public List<JobResponse> getJobByCompany(Long companyId) {
        List<Job> jobs=jobRepository.findByCompanyId(companyId);
        return jobs.stream().map(
                this::convertToResponse
        ).collect(Collectors.toList());
    }

    @Override
    public JobResponse updateJob(Long jobId, Long employerId, JobRequest request) throws Exception {
        Job job = jobRepository.findById(jobId).orElseThrow(
                () -> new NotFound("Job Not Found")
        );
        assertEmployer(job,employerId);
        jobMapper.updateEntity(job,request);
        return convertToResponse(jobRepository.save(job));
    }

    @Override
    @Transactional
    public JobResponse publishJob(Long jobId, Long employerId) throws Exception {
        Job job = jobRepository.findById(jobId).orElseThrow(
                () -> new NotFound("Job Not Found")
        );
        assertEmployer(job, employerId);
        if (job.getStatus()==JobStatus.CLOSED || job.getStatus()==JobStatus.EXPIRED){
            throw new Exception("Job is Expired");
        }
        job.setStatus(JobStatus.OPEN);
        job.setPublishedAt(LocalDateTime.now());
        job.setActive(true);
        return convertToResponse(jobRepository.save(job));
    }

    @Override
    public JobResponse closeJob(Long jobId, Long employerId) throws Exception {
        Job job = jobRepository.findById(jobId).orElseThrow(
                () -> new NotFound("Job Not Found")
        );
        assertEmployer(job, employerId);
        if (job.getStatus()==JobStatus.CLOSED || job.getStatus()==JobStatus.EXPIRED){
            throw new Exception("Job is Expired");
        }
        job.setStatus(JobStatus.CLOSED);
        job.setClosedAt(LocalDateTime.now());
        job.setActive(false);
        return convertToResponse(jobRepository.save(job));
    }

    @Override
    public void deleteJob(Long jobId, Long employerId) throws Exception {
        Job job = jobRepository.findById(jobId).orElseThrow(
                () -> new NotFound("Job Not Found")
        );
        assertEmployer(job,employerId);
        jobRepository.delete(job);

    }

    @Override
    @Transactional
    public List<JobResponse> getAllJobsAdmin() {
        return jobRepository.findAll()
                .stream().map(
                        this::convertToResponse
                ).collect(Collectors.toList());
    }

    private JobResponse convertToResponse(Job savedJob) {
        // todo: fetch company response
        CompanyResponse companyResponse = CompanyResponse.builder()
                .id(savedJob.getCompanyId())
                .build();

        return jobMapper.toResponse(savedJob, companyResponse);
    }

    private void assertEmployer(Job job, Long employerId) throws Exception {
        if (!job.getEmployerId().equals(employerId)){
            throw new Exception("You not the employer who posted this job");
        }
    }
}
