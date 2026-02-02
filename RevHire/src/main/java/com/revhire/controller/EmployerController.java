package com.revhire.controller;

import com.revhire.dto.JobRequest;
import com.revhire.entity.Job;
import com.revhire.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employer")
public class EmployerController {

    private final JobService jobService;

    public EmployerController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/job")
    public ResponseEntity<Job> postJob(@RequestBody JobRequest req) {
        return ResponseEntity.ok(jobService.postJob(req));
    }

    @GetMapping("/jobs")
    public List<Job> myJobs() {
        return jobService.getAllJobs();
    }

    @PutMapping("/job/{id}")
    public ResponseEntity<Job> updateJob(
            @PathVariable Long id,
            @RequestBody JobRequest req) {

        return ResponseEntity.ok(jobService.updateJob(id, req));
    }

    @PutMapping("/job/{id}/close")
    public ResponseEntity<String> closeJob(@PathVariable Long id) {
        jobService.closeJob(id);
        return ResponseEntity.ok("Job closed");
    }
}


