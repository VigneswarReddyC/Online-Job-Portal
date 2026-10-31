package com.klef.ms.sdp.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfileResponse {
private Long id;
private String fullName;
private String email;
private String skills;
private String experience;
private String education;
private String contact;
private String location;
private String resumeUrl;
private String role;
}