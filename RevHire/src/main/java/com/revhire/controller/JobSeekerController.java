package com.revhire.controller;

import com.revhire.dto.JobSeekerProfileRequest;
import com.revhire.service.JobSeekerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobseeker")
public class JobSeekerController {

    private final JobSeekerService jobSeekerService;

    public JobSeekerController(JobSeekerService jobSeekerService) {
        this.jobSeekerService = jobSeekerService;
    }

    //  COMPLETE PROFILE
    @PostMapping("/profile")
    public ResponseEntity<String> completeProfile(
            @RequestBody JobSeekerProfileRequest request) {

        jobSeekerService.completeProfile(request);
        return ResponseEntity.ok("Profile completed successfully");
    }

    //  UPDATE PROFILE
    @PutMapping("/profile")
    public ResponseEntity<String> updateProfile(
            @RequestBody JobSeekerProfileRequest request) {

        jobSeekerService.completeProfile(request);
        return ResponseEntity.ok("Profile updated successfully");
    }
}
