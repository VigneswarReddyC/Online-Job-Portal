package com.klef.ms.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.repository.ProfileRepository;

@Service
public class ProfileServiceImpl implements ProfileService
{
    @Autowired
    private ProfileRepository repo;

    @Override
    public Profile addProfile(Profile profile)
    {
        return repo.save(profile);
    }

    @Override
    public List<Profile> displayAllProfiles()
    {
        return repo.findAll();
    }

    @Override
    public Profile updateProfile(Profile p)
    {
        Optional<Profile> optional = repo.findById(p.getId());

        if(optional.isPresent())
        {
            Profile profile = optional.get();

            profile.setFullName(p.getFullName());
            profile.setEmail(p.getEmail());
            profile.setPassword(p.getPassword());
            profile.setContact(p.getContact());
            profile.setLocation(p.getLocation());
            profile.setSkills(p.getSkills());
            profile.setEducation(p.getEducation());
            profile.setExperience(p.getExperience());
            profile.setResumeUrl(p.getResumeUrl());

            return repo.save(profile);
        }
        else
        {
            return null;
        }
    }

    @Override
    public Profile displayProfileById(Long id)
    {
        return repo.findById(id).orElse(null);
    }

    @Override
    public String deleteProfileById(Long id)
    {
        boolean status = repo.existsById(id);

        if(status)
        {
            repo.deleteById(id);
            return "Profile Deleted Successfully";
        }
        else
        {
            return "Profile ID Not Found";
        }
    }
}