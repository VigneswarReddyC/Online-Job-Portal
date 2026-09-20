package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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
@Validated
@RequestMapping("/job")
public class JobController
{
    @Autowired
    private JobService jobService;

    @GetMapping("/")
    public String home()
    {
        return "Job Service Project";
    }

    @PostMapping("/add")
    public ResponseEntity<Job> addJob(@RequestBody Job job)
    {
        return new ResponseEntity<>(
                jobService.addJob(job),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Job>> getAllJobs()
    {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/display/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id)
    {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Job> updateJob(
            @PathVariable Long id,
            @RequestBody Job job)
    {
        return ResponseEntity.ok(
                jobService.updateJob(id, job)
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id)
    {
        return ResponseEntity.ok(
                jobService.deleteJob(id)
        );
    }
}