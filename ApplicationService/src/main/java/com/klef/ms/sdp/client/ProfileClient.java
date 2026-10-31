package com.klef.ms.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.klef.ms.sdp.configuration.FeignConfig;
import com.klef.ms.sdp.dto.ProfileResponse;

@FeignClient(
    name = "ProfileService",
    configuration = FeignConfig.class
)
public interface ProfileClient {

    @GetMapping("/profile/display")
    ProfileResponse getProfileById(
        @RequestParam("id") Long id
    );
}