package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.entity.Application;

public interface ApplicationService {

    public Application addApplication(Application application);

    public List<Application> displayAllApplications();

    public Application updateApplication(Application application);

    public Application displayApplicationById(Long id);

    public String deleteApplicationById(Long id);
}