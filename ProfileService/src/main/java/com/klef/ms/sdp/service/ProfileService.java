package com.klef.ms.sdp.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.LoginResponse;
import com.klef.ms.sdp.entity.Profile;

public interface ProfileService
{
    Profile addProfile(Profile profile);

    List<Profile> displayAllProfiles();

    Profile updateProfile(Profile profile);

    Profile displayProfileById(Long id);

    String deleteProfileById(Long id);

    LoginResponse login(LoginRequest request);

    UserDetails loadUserByUsername(String username);
}