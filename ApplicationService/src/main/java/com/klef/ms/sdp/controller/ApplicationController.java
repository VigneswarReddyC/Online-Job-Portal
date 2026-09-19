package com.klef.ms.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
    public String home() {
        return "Application Service is Running";
    }

    @PostMapping("/add")
    public Application addApplication(@RequestBody Application application) {
        return service.addApplication(application);
    }

    @GetMapping("/displayall")
    public List<Application> displayAllApplications() {
        return service.displayAllApplications();
    }

    @GetMapping("/display")
    public Application displayApplicationById(@RequestParam Long id) {
        return service.displayApplicationById(id);
    }

    @PutMapping("/update")
    public Application updateApplication(@RequestBody Application application) {
        return service.updateApplication(application);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteApplicationById(@org.springframework.web.bind.annotation.PathVariable Long id) {
        return service.deleteApplicationById(id);
    }
}