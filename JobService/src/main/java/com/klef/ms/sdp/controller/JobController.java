package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klef.ms.sdp.entity.Job;
import com.klef.ms.sdp.service.JobService;

@RestController
@RequestMapping("/job")
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping("/")
    public String test() {
        return "Job Service Project";
    }

    @PostMapping("/add")
    public ResponseEntity<Job> addJob(@RequestBody Job job) {

        Job j = service.addJob(job);

        return ResponseEntity.status(201).body(j);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Job>> displayAllJobs() {

        List<Job> jobs = service.displayAllJobs();

        return ResponseEntity.status(200).body(jobs);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayJobById(@RequestParam Long id) {

        Job job = service.displayJobById(id);

        if (job != null) {
            return ResponseEntity.status(200).body(job);
        } else {
            return ResponseEntity.status(404).body("Job ID Not Found");
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateJob(@RequestBody Job job) {

        Job j = service.updateJob(job);

        if (j != null) {
            return ResponseEntity.ok(j);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Job ID Not Found");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id) {

        String message = service.deleteJobById(id);

        return new ResponseEntity<>(message, HttpStatus.OK);
    }
    
    @GetMapping("/fetch")
    public ResponseEntity<List<Job>> fetchJobsFromAPI() {

        List<Job> jobs = service.fetchJobsFromAPI();

        return ResponseEntity.status(200).body(jobs);
    }
}