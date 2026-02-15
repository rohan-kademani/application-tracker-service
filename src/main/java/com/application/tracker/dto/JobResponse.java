package com.application.tracker.dto;

import com.application.tracker.enums.JobStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class JobResponse {

    private UUID id;

    private String companyName;

    private String jobTitle;

    private String location;

    private String salaryRange;

    private JobStatus status;

    private LocalDateTime appliedDate;

    private LocalDateTime lastUpdated;

    private String notes;

    private String recruiterEmail;
}
