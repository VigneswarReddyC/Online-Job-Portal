package com.klef.ms.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.klef.ms.sdp.dto.JobResponse;

@FeignClient(name = "JobService")
public interface JobClient {

    @GetMapping("/job/display")
    JobResponse getJobById(@RequestParam Long id);
}