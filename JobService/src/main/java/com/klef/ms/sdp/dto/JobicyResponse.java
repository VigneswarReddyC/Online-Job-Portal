package com.klef.ms.sdp.dto;

import java.util.List;

public class JobicyResponse {

    private int jobCount;

    private List<JobicyJob> jobs;

    public JobicyResponse() {
    }

    public int getJobCount() {
        return jobCount;
    }

    public void setJobCount(int jobCount) {
        this.jobCount = jobCount;
    }

    public List<JobicyJob> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobicyJob> jobs) {
        this.jobs = jobs;
    }

    @Override
    public String toString() {
        return "JobicyResponse{" +
                "jobCount=" + jobCount +
                ", jobs=" + jobs +
                '}';
    }
}