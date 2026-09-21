package com.klef.ms.sdp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.klef.ms.sdp.dto.JobRequest;
import com.klef.ms.sdp.dto.JobicyJob;
import com.klef.ms.sdp.dto.JobicyResponse;
import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.entity.Recruiter;
import com.klef.ms.sdp.repository.JobRepository;
import com.klef.ms.sdp.repository.RecruiterRepository;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository repo;

    @Autowired
    private RecruiterRepository recruiterRepo;

    @Autowired
    private RestTemplate restTemplate;


    @Override
    public Job addJob(JobRequest request) {

        Optional<Recruiter> optionalRecruiter =
                recruiterRepo.findById(request.getRecruiterId());

        if (optionalRecruiter.isEmpty()) {
            throw new RuntimeException("Recruiter ID Not Found");
        }

        Recruiter recruiter = optionalRecruiter.get();

        if (!"RECRUITER".equalsIgnoreCase(recruiter.getRole())) {
            throw new RuntimeException("User is not a RECRUITER");
        }

        Job job = new Job();

        job.setJobTitle(request.getJobTitle());
        job.setCompanyName(request.getCompanyName());
        job.setJobGeo(request.getJobGeo());
        job.setJobDescription(request.getJobDescription());
        job.setJobType(request.getJobType());
        job.setJobLevel(request.getJobLevel());
        job.setUrl(request.getUrl());

        job.setRecruiter(recruiter);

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


    @Override
    public List<Job> fetchJobsFromAPI() {

        String url =
                "https://jobicy.com/api/v2/remote-jobs?count=20";

        JobicyResponse response =
                restTemplate.getForObject(url, JobicyResponse.class);

        List<Job> savedJobs = new ArrayList<>();

        if (response != null && response.getJobs() != null) {

            for (JobicyJob apiJob : response.getJobs()) {

                Job job = new Job();

                job.setJobTitle(apiJob.getJobTitle());
                job.setCompanyName(apiJob.getCompanyName());
                job.setJobGeo(apiJob.getJobGeo());
                job.setJobDescription(apiJob.getJobDescription());
                job.setJobLevel(apiJob.getJobLevel());
                job.setUrl(apiJob.getUrl());

                if (apiJob.getJobType() != null
                        && !apiJob.getJobType().isEmpty()) {

                    job.setJobType(apiJob.getJobType().get(0));
                }

                Job savedJob = repo.save(job);

                savedJobs.add(savedJob);
            }
        }

        return savedJobs;
    }
}