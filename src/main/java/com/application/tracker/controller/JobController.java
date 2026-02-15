package com.application.tracker.controller;

import com.application.tracker.dto.JobRequest;
import com.application.tracker.dto.JobResponse;
import com.application.tracker.enums.JobStatus;
import com.application.tracker.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService service;

    @PostMapping
    public JobResponse create(@RequestBody JobRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<JobResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public JobResponse get(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PutMapping("/{id}/status")
    public JobResponse updateStatus(@PathVariable UUID id,
                                    @RequestParam JobStatus status) {
        return service.updateStatus(id, status);
    }
}
