package com.klef.ms.sdp.service;

import java.util.List;
import com.klef.ms.sdp.client.ProfileClient;
import com.klef.ms.sdp.dto.ProfileResponse;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.client.JobClient;
import com.klef.ms.sdp.dto.JobResponse;
import com.klef.ms.sdp.entity.Application;
import com.klef.ms.sdp.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository repo;
    
    @Autowired
    private ProfileClient profileClient;
    
    @Autowired
    private JobClient jobClient;

   
    @Override
    public Application addApplication(Application application) {

        if (application.getJobId() == null ||
            application.getProfileId() == null) {
            throw new IllegalArgumentException(
                "Job ID and Profile ID are required"
            );
        }

        // Validate Job through Job Service
        JobResponse job =
            jobClient.getJobById(application.getJobId());

        if (job == null) {
            throw new RuntimeException("Job not found");
        }

        // Validate Profile through Profile Service
        ProfileResponse profile =
            profileClient.getProfileById(application.getProfileId());

        if (profile == null) {
            throw new RuntimeException("Profile not found");
        }

        application.setStatus("APPLIED");
        application.setAppliedDate(java.time.LocalDateTime.now());

        return repo.save(application);
    }

    @Override
    public List<Application> displayAllApplications() {
        return repo.findAll();
    }

    @Override
    public Application updateApplication(Application a) {

        Optional<Application> optional = repo.findById(a.getId());

        if (optional.isPresent()) {

            Application application = optional.get();

            application.setStatus(a.getStatus());

            return repo.save(application);

        } else {
            return null;
        }
    }

    @Override
    public Application displayApplicationById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public String deleteApplicationById(Long id) {

        boolean status = repo.existsById(id);

        if (status) {

            repo.deleteById(id);

            return "Application Deleted Successfully";

        } else {

            return "Application ID Not Found";
        }
    }
}