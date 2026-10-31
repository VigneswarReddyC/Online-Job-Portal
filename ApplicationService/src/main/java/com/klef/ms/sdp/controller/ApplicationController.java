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

import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.service.ApplicationService;

@RestController
@RequestMapping("/application")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @GetMapping("/")
    public String test() {
        return "Application Service Project";
    }

    @PostMapping("/add")
    public ResponseEntity<?> addApplication(
            @RequestBody Application application) {

        try {
            Application saved = service.addApplication(application);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(saved);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_GATEWAY)
                    .body("Unable to validate job/profile: " + e.getMessage());
        }
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Application>> displayAllApplications() {

        List<Application> applications =
                service.displayAllApplications();

        return ResponseEntity.status(200).body(applications);
    }

    @GetMapping("/display")
    public ResponseEntity<?> displayApplicationById(
            @RequestParam Long id) {

        Application application =
                service.displayApplicationById(id);

        if (application != null) {
            return ResponseEntity.status(200).body(application);
        } else {
            return ResponseEntity.status(404)
                    .body("Application ID Not Found");
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateApplication(
            @RequestBody Application application) {

        Application a = service.updateApplication(application);

        if (a != null) {
            return ResponseEntity.ok(a);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Application ID Not Found");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteApplicationById(
            @PathVariable Long id) {

        String message = service.deleteApplicationById(id);

        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}