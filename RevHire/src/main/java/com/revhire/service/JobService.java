package com.revhire.service;

import com.revhire.dto.JobRequest;
import com.revhire.entity.Job;
import com.revhire.exception.BusinessException;
import com.revhire.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepo;

    public JobService(JobRepository jobRepo) {
        this.jobRepo = jobRepo;
    }

    public Job postJob(JobRequest req) {

        Job job = new Job();
        job.setTitle(req.getTitle());
        job.setDescription(req.getDescription());
        job.setLocation(req.getLocation());
        job.setStatus("OPEN");

        return jobRepo.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    public void closeJob(Long id) {

        Job job = jobRepo.findById(id)
                .orElseThrow(() -> new BusinessException("Job not found"));

        job.setStatus("CLOSED");
        jobRepo.save(job);
    }

    public Job updateJob(Long id, JobRequest req) {

        Job job = jobRepo.findById(id)
                .orElseThrow(() -> new BusinessException("Job not found"));

        if (req.getTitle() != null)
            job.setTitle(req.getTitle());

        if (req.getDescription() != null)
            job.setDescription(req.getDescription());

        if (req.getLocation() != null)
            job.setLocation(req.getLocation());

        return jobRepo.save(job);
    }
}
