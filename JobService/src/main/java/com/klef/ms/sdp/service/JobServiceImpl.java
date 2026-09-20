package com.klef.ms.sdp.service;

import java.util.List;
import java.util.Optional;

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
    public Job updateJob(Long id, Job job)
    {
        Optional<Job> optional = jobRepository.findById(id);

        if (optional.isPresent())
        {
            Job existingJob = optional.get();

            existingJob.setJobTitle(job.getJobTitle());
            existingJob.setCompanyName(job.getCompanyName());
            existingJob.setJobGeo(job.getJobGeo());
            existingJob.setJobDescription(job.getJobDescription());
            existingJob.setJobType(job.getJobType());
            existingJob.setJobLevel(job.getJobLevel());
            existingJob.setUrl(job.getUrl());

            return jobRepository.save(existingJob);
        }

        return null;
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
    public String deleteJob(Long id)
    {
        Optional<Job> optional = jobRepository.findById(id);

        if (optional.isPresent())
        {
            jobRepository.deleteById(id);

            return "Job deleted successfully";
        }

        return "Job ID not found to delete";
    }
}