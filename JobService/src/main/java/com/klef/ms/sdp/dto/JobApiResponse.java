package com.klef.ms.sdp.dto;

import java.util.List;

public class JobApiResponse
{
    private Long id;
    private String jobTitle;
    private String companyName;
    private String jobGeo;
    private String jobDescription;
    private List<String> jobType;
    private String jobLevel;
    private String url;

    public JobApiResponse()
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