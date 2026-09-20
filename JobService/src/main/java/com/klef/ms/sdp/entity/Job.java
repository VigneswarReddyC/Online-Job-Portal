package com.klef.ms.sdp.entity;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "jobs")
public class Job
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String jobTitle;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String jobGeo;

    @Column(length = 10000)
    private String jobDescription;

    @ElementCollection
    @CollectionTable(name = "job_types")
    private List<String> jobType;

    @Column
    private String jobLevel;

    @Column
    private String url;

    public Job()
    {
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getJobTitle()
    {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle)
    {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName()
    {
        return companyName;
    }

    public void setCompanyName(String companyName)
    {
        this.companyName = companyName;
    }

    public String getJobGeo()
    {
        return jobGeo;
    }

    public void setJobGeo(String jobGeo)
    {
        this.jobGeo = jobGeo;
    }

    public String getJobDescription()
    {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription)
    {
        this.jobDescription = jobDescription;
    }

    public List<String> getJobType()
    {
        return jobType;
    }

    public void setJobType(List<String> jobType)
    {
        this.jobType = jobType;
    }

    public String getJobLevel()
    {
        return jobLevel;
    }

    public void setJobLevel(String jobLevel)
    {
        this.jobLevel = jobLevel;
    }

    public String getUrl()
    {
        return url;
    }

    public void setUrl(String url)
    {
        this.url = url;
    }
}