package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.service.JobService;

@RestController
@RequestMapping("/job")
public class JobController
{
    @Autowired
    private JobService jobService;

    @PostMapping("/add")
    public Job addJob(@RequestBody Job job)
    {
        return jobService.addJob(job);
    }

    @PutMapping("/update")
    public Job updateJob(@RequestBody Job job)
    {
        return jobService.updateJob(job);
    }

    @GetMapping("/get/{id}")
    public Job getJobById(@PathVariable Long id)
    {
        return jobService.getJobById(id);
    }

    @GetMapping("/displayall")
    public List<Job> getAllJobs()
    {
        return jobService.getAllJobs();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id)
    {
        jobService.deleteJob(id);

        return "Job deleted successfully";
    }
}