package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService
{
    @Autowired
    private JobRepository jobRepository;

    @Override
    public Job addJob(Job job)
    {
        return jobRepository.save(job);
    }

    @Override
    public Job updateJob(Job job)
    {
        return jobRepository.save(job);
    }

    @Override
    public Job getJobById(Long id)
    {
        return jobRepository.findById(id).orElse(null);
    }

    @Override
    public List<Job> getAllJobs()
    {
        return jobRepository.findAll();
    }

    @Override
    public void deleteJob(Long id)
    {
        jobRepository.deleteById(id);
    }
}