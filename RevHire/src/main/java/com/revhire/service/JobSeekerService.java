package com.revhire.service;

import com.revhire.dto.JobSeekerProfileRequest;
import com.revhire.dto.JobSeekerProfileUpdateRequest;
import com.revhire.entity.User;
import com.revhire.exception.BusinessException;
import com.revhire.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class JobSeekerService {

    private final UserRepository userRepo;

    public JobSeekerService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void completeProfile(JobSeekerProfileRequest req) {

        User user = userRepo.findById(req.userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        user.setFullName(req.fullName);
        user.setPhone(req.phone);
        user.setLocation(req.location);
        user.setExperience(req.experience);

        userRepo.save(user);
    }

    public void updateProfile(JobSeekerProfileUpdateRequest req) {

        User user = userRepo.findById(req.userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        if (req.phone != null)
            user.setPhone(req.phone);

        if (req.location != null)
            user.setLocation(req.location);

        if (req.experience >= 0)
            user.setExperience(req.experience);

        userRepo.save(user);
    }

}

