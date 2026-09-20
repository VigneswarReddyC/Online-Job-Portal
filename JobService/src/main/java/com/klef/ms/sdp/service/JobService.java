package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.entity.Job;

public interface JobService
{
    Job addJob(Job job);

    Job updateJob(Job job);

    Job getJobById(Long id);

    List<Job> getAllJobs();

    void deleteJob(Long id);
}