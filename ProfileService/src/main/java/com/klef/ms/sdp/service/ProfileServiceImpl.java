package com.klef.ms.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.ms.sdp.dto.LoginRequest;
import com.klef.ms.sdp.dto.LoginResponse;
import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.entity.Role;
import com.klef.ms.sdp.repository.ProfileRepository;
import com.klef.ms.sdp.security.JwtUtil;

@Service
public class ProfileServiceImpl implements ProfileService
{
    @Autowired
    private ProfileRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Profile addProfile(Profile profile)
    {
        // Every normal registration is a JOB_SEEKER
        profile.setRole(Role.JOB_SEEKER);

        // Encrypt password before storing
        profile.setPassword(
            passwordEncoder.encode(profile.getPassword())
        );

        return repo.save(profile);
    }

    @Override
    public List<Profile> displayAllProfiles()
    {
        return repo.findAll();
    }

    @Override
    public Profile updateProfile(Profile profile)
    {
        Optional<Profile> obj = repo.findById(profile.getId());

        if(obj.isPresent())
        {
            Profile existing = obj.get();

            existing.setFullName(profile.getFullName());
            existing.setEmail(profile.getEmail());
            existing.setContact(profile.getContact());
            existing.setLocation(profile.getLocation());
            existing.setSkills(profile.getSkills());
            existing.setEducation(profile.getEducation());
            existing.setExperience(profile.getExperience());
            existing.setResumeUrl(profile.getResumeUrl());

            // Do NOT overwrite password
            // Do NOT overwrite role

            return repo.save(existing);
        }

        return null;
    }

    @Override
    public Profile displayProfileById(Long id)
    {
        Optional<Profile> obj = repo.findById(id);

        if(obj.isPresent())
        {
            return obj.get();
        }

        return null;
    }

    @Override
    public String deleteProfileById(Long id)
    {
        Optional<Profile> obj = repo.findById(id);

        if(obj.isPresent())
        {
            repo.deleteById(id);
            return "Profile Deleted Successfully";
        }

        return "Profile ID Not Found";
    }

    @Override
    public LoginResponse login(LoginRequest request)
    {
        Profile profile = repo.findByEmail(request.getEmail())
                .orElse(null);

        if(profile == null)
        {
            throw new RuntimeException("Invalid Email or Password");
        }

        boolean passwordMatches =
                passwordEncoder.matches(
                    request.getPassword(),
                    profile.getPassword()
                );

        if(!passwordMatches)
        {
            throw new RuntimeException("Invalid Email or Password");
        }

        UserDetails userDetails =
                loadUserByUsername(profile.getEmail());

        String token = jwtUtil.generateToken(userDetails);

        return new LoginResponse(
                "Login Successful",
                token,
                profile.getEmail(),
                profile.getRole().name()
        );
    }

    @Override
    public UserDetails loadUserByUsername(String username)
    {
        Profile profile = repo.findByEmail(username)
                .orElseThrow(
                    () -> new UsernameNotFoundException(
                        "Profile not found with email: " + username
                    )
                );

        return User.builder()
                .username(profile.getEmail())
                .password(profile.getPassword())
                .authorities("ROLE_" + profile.getRole().name())
                .build();
    }
}