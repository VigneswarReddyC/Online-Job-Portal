package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.dto.JobRequest;
import com.klef.ms.sdp.entity.Job;

public interface JobService {

    public Job addJob(JobRequest request);

    public List<Job> displayAllJobs();

    public Job updateJob(Job job);

    public Job displayJobById(Long id);

    public String deleteJobById(Long id);

    public List<Job> fetchJobsFromAPI();
}