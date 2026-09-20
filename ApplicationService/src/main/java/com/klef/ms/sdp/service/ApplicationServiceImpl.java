package com.klef.ms.sdp.service;

import java.util.List;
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
    private JobClient jobClient;

    @Override
    public Application addApplication(Application application) {

        JobResponse job = jobClient.getJobById(application.getJobId());

        if (job == null) {
            return null;
        }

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