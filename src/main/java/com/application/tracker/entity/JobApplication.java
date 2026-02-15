package com.application.tracker.entity;

import com.application.tracker.enums.JobStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "job_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobApplication {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String jobTitle;

    private String location;
    private String salaryRange;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    private LocalDateTime appliedDate;
    private LocalDateTime lastUpdated;

    @Column(length = 2000)
    private String notes;

    private String recruiterEmail;
}
