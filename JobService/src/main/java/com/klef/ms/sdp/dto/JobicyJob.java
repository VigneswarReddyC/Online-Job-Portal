package com.klef.ms.sdp.dto;

import java.util.List;

public class JobicyJob {

    private Long id;
    private String url;
    private String jobTitle;
    private String companyName;
    private List<String> jobType;
    private String jobGeo;
    private String jobLevel;
    private String jobDescription;

    public JobicyJob() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public List<String> getJobType() {
        return jobType;
    }

    public void setJobType(List<String> jobType) {
        this.jobType = jobType;
    }

    public String getJobGeo() {
        return jobGeo;
    }

    public void setJobGeo(String jobGeo) {
        this.jobGeo = jobGeo;
    }

    public String getJobLevel() {
        return jobLevel;
    }

    public void setJobLevel(String jobLevel) {
        this.jobLevel = jobLevel;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    @Override
    public String toString() {
        return "JobicyJob{" +
                "id=" + id +
                ", url='" + url + '\'' +
                ", jobTitle='" + jobTitle + '\'' +
                ", companyName='" + companyName + '\'' +
                ", jobType=" + jobType +
                ", jobGeo='" + jobGeo + '\'' +
                ", jobLevel='" + jobLevel + '\'' +
                ", jobDescription='" + jobDescription + '\'' +
                '}';
    }
}