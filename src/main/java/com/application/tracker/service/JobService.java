package com.application.tracker.service;

import com.application.tracker.dto.JobRequest;
import com.application.tracker.dto.JobResponse;
import com.application.tracker.entity.JobApplication;
import com.application.tracker.enums.JobStatus;
import com.application.tracker.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository repository;

    public JobResponse create(JobRequest request) {

        JobApplication job = JobApplication.builder()
                .companyName(request.getCompanyName())
                .jobTitle(request.getJobTitle())
                .location(request.getLocation())
                .salaryRange(request.getSalaryRange())
                .notes(request.getNotes())
                .recruiterEmail(request.getRecruiterEmail())
                .status(JobStatus.APPLIED)
                .appliedDate(LocalDateTime.now())
                .lastUpdated(LocalDateTime.now())
                .build();

        return map(repository.save(job));
    }

    public List<JobResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    public JobResponse getById(UUID id) {
        return map(repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found")));
    }

    public JobResponse updateStatus(UUID id, JobStatus newStatus) {

        JobApplication job = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        validateTransition(job.getStatus(), newStatus);

        job.setStatus(newStatus);
        job.setLastUpdated(LocalDateTime.now());

        return map(repository.save(job));
    }

    private void validateTransition(JobStatus current, JobStatus next) {

        if (current == JobStatus.APPLIED && next == JobStatus.INTERVIEW) return;
        if (current == JobStatus.INTERVIEW &&
                (next == JobStatus.OFFER || next == JobStatus.REJECTED)) return;
        if (current == JobStatus.OFFER &&
                (next == JobStatus.ACCEPTED || next == JobStatus.REJECTED)) return;

        throw new IllegalStateException("Invalid status transition");
    }

    private JobResponse map(JobApplication job) {
        return JobResponse.builder()
                .id(job.getId())
                .companyName(job.getCompanyName())
                .jobTitle(job.getJobTitle())
                .location(job.getLocation())
                .salaryRange(job.getSalaryRange())
                .status(job.getStatus())
                .appliedDate(job.getAppliedDate())
                .lastUpdated(job.getLastUpdated())
                .notes(job.getNotes())
                .recruiterEmail(job.getRecruiterEmail())
                .build();
    }
}
