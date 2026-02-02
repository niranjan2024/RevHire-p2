package com.revhire.service;

import com.revhire.exception.BusinessException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.revhire.entity.Application;
import com.revhire.entity.Job;
import com.revhire.entity.User;
import com.revhire.repository.ApplicationRepository;

import java.util.List;

@Service
public class ApplicationService {

    private static final Logger log =
            LoggerFactory.getLogger(ApplicationService.class);

    private final ApplicationRepository appRepo;
    private final NotificationService notificationService;

    public ApplicationService(ApplicationRepository appRepo,
                              NotificationService notificationService) {
        this.appRepo = appRepo;
        this.notificationService = notificationService;
    }

    public Application apply(Job job, User user) {
        log.info("Applying for jobId={} by userId={}",
                job.getJobId(), user.getUserId());

        Application app = new Application();
        app.setJob(job);
        app.setUser(user);
        app.setStatus("APPLIED");

        Application savedApp = appRepo.save(app);

        log.info("Application created with applicationId={}",
                savedApp.getApplicationId());

        return savedApp;
    }

    public List<Application> getApplicationsByJob(Long jobId) {
        log.info("Fetching applications for jobId={}", jobId);

        return appRepo.findByJob_JobId(jobId);
    }

    @Transactional
    public void shortlistApplication(Long applicationId) {

        log.info("Shortlisting applicationId={}", applicationId);

        Application app = appRepo.findById(applicationId)
                .orElseThrow(() -> {
                    log.error("Application not found for id={}", applicationId);
                    return new BusinessException("Application not found");
                });

        app.setStatus("SHORTLISTED");

        log.info("Application {} shortlisted for job '{}'",
                applicationId,
                app.getJob().getTitle());

        notificationService.notify(
                app.getUser(),
                "You have been shortlisted for job: " + app.getJob().getTitle()
        );

        log.info("Notification sent to userId={}",
                app.getUser().getUserId());

        appRepo.save(app);
    }

    public List<Application> getApplicationsByUser(Long userId) {
        return appRepo.findByUser_UserId(userId);
    }

}
