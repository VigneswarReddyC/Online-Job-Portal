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

import com.klef.ms.sdp.dto.JobRequest;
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
    public ResponseEntity<?> addJob(
            @RequestBody JobRequest request) {

        try {

            Job job = service.addJob(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(job);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }


    @GetMapping("/displayall")
    public ResponseEntity<List<Job>> displayAllJobs() {

        List<Job> jobs = service.displayAllJobs();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(jobs);
    }


    @GetMapping("/display")
    public ResponseEntity<?> displayJobById(
            @RequestParam Long id) {

        Job job = service.displayJobById(id);

        if (job != null) {

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(job);

        } else {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Job ID Not Found");
        }
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateJob(
            @RequestBody Job job) {

        Job j = service.updateJob(job);

        if (j != null) {

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(j);

        } else {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Job ID Not Found");
        }
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJobById(
            @PathVariable Long id) {

        String message =
                service.deleteJobById(id);

        return new ResponseEntity<>(
                message,
                HttpStatus.OK
        );
    }


    @GetMapping("/fetch")
    public ResponseEntity<List<Job>> fetchJobsFromAPI() {

        List<Job> jobs =
                service.fetchJobsFromAPI();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(jobs);
    }
}