package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.ms.sdp.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long>
{
}