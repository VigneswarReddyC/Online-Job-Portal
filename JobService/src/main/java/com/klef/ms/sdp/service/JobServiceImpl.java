package com.klef.ms.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository repo;

    @Override
    public Job addJob(Job job) {
        return repo.save(job);
    }

    @Override
    public List<Job> displayAllJobs() {
        return repo.findAll();
    }

    @Override
    public Job updateJob(Job j) {

        Optional<Job> optional = repo.findById(j.getId());

        if (optional.isPresent()) {

            Job job = optional.get();

            job.setJobTitle(j.getJobTitle());
            job.setCompanyName(j.getCompanyName());
            job.setJobGeo(j.getJobGeo());
            job.setJobDescription(j.getJobDescription());
            job.setJobType(j.getJobType());
            job.setJobLevel(j.getJobLevel());
            job.setUrl(j.getUrl());

            return repo.save(job);

        } else {
            return null;
        }
    }

    @Override
    public Job displayJobById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public String deleteJobById(Long id) {

        boolean status = repo.existsById(id);

        if (status) {

            repo.deleteById(id);

            return "Job Deleted Successfully";

        } else {

            return "Job ID Not Found";
        }
    }
}