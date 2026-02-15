package com.application.tracker.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class JobRequest {

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    private String location;

    private String salaryRange;

    @Size(max = 2000, message = "Notes cannot exceed 2000 characters")
    private String notes;

    @Email(message = "Invalid recruiter email format")
    private String recruiterEmail;
}
