package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.JobRequest;
import com.hirenest.ai.dto.request.JobSearchRequest;
import com.hirenest.ai.dto.response.JobResponse;

import java.util.List;

public interface JobService {

    JobResponse createJob(Long employerId, JobRequest request);
    JobResponse getJobById(Long id);
    List<JobResponse> getJobs(JobSearchRequest request);
    List<JobResponse> getJobByCompany(Long companyId);
    JobResponse updateJob(Long jobId, Long employerId, JobRequest  request) throws Exception;
    JobResponse publishJob(Long jobId, Long employerId ) throws Exception;
    JobResponse closeJob(Long jobId, Long employerId ) throws Exception;
    void  deleteJob(Long jobId, Long employerId) throws Exception;
    List<JobResponse> getAllJobsAdmin();
}
