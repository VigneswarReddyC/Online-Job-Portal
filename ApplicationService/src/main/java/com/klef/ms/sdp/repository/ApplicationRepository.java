package com.klef.ms.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.ms.sdp.entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

}