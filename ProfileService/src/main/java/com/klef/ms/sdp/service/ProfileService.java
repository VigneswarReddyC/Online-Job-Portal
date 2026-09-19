package com.klef.ms.sdp.service;

import java.util.List;

import com.klef.ms.sdp.entity.Profile;

public interface ProfileService
{
    Profile addProfile(Profile profile);

    List<Profile> displayAllProfiles();

    Profile updateProfile(Profile profile);

    Profile displayProfileById(Long id);

    String deleteProfileById(Long id);
}