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

import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.service.ProfileService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/profile")
public class ProfileController
{
    @Autowired
    private ProfileService service;

    // Public API
    @GetMapping("/")
    public String test()
    {
        return "Profile Service Project";
    }

    // Public API - used for JOB_SEEKER registration
    @PostMapping("/add")
    public ResponseEntity<Profile> addProfile(@RequestBody Profile profile)
    {
        Profile p = service.addProfile(profile);
        return ResponseEntity.status(201).body(p);
    }

    // Protected API - JOB_SEEKER
    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/displayall")
    public ResponseEntity<List<Profile>> displayAllProfiles()
    {
        List<Profile> profiles = service.displayAllProfiles();
        return ResponseEntity.status(200).body(profiles);
    }

    // Protected API - JOB_SEEKER
    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/display")
    public ResponseEntity<?> displayProfileById(@RequestParam Long id)
    {
        Profile profile = service.displayProfileById(id);

        if(profile != null)
            return ResponseEntity.status(200).body(profile);
        else
            return ResponseEntity.status(404).body("Profile ID Not Found");
    }

    // Protected API - JOB_SEEKER
    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/update")
    public ResponseEntity<?> updateProfile(@RequestBody Profile profile)
    {
        Profile p = service.updateProfile(profile);

        if(p != null)
            return ResponseEntity.ok(p);
        else
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Profile ID Not Found");
    }

    // Protected API - JOB_SEEKER
    @SecurityRequirement(name = "bearerAuth")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProfileById(@PathVariable Long id)
    {
        String message = service.deleteProfileById(id);

        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}